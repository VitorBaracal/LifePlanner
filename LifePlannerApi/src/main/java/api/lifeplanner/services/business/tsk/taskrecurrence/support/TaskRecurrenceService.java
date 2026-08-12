package api.lifeplanner.services.business.tsk.taskrecurrence.support;

import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.dao.modules.tsk.TaskRecurrenceDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskRecurrenceInterval;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.modules.TaskUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Domain service that creates recurrence series and materializes occurrence tasks (clone from mother).
 */

@Service
public class TaskRecurrenceService {

    private static final int DEFAULT_HORIZON = 2;
    private static final int MIN_HORIZON = 1;
    private static final int MAX_HORIZON = 12;
    private static final Set<EnumTaskStatus> CLOSED_STATUSES = EnumSet.of(
        EnumTaskStatus.FINISHED,
        EnumTaskStatus.CANCELLED
    );

    private final TaskRecurrenceDao taskRecurrenceDao;
    private final TaskDao taskDao;
    private final TaskDependencyDao taskDependencyDao;

    public TaskRecurrenceService(
        TaskRecurrenceDao taskRecurrenceDao,
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao
    ) {
        this.taskRecurrenceDao = taskRecurrenceDao;
        this.taskDao = taskDao;
        this.taskDependencyDao = taskDependencyDao;
    }

    @Transactional
    public TaskRecurrence createSeries(
        Task mother,
        EnumTaskRecurrenceInterval intervalUnit,
        Integer intervalValue,
        LocalDateTime endsAt,
        boolean includeChildren,
        Integer horizon,
        User actor
    ) {
        TaskUtils.assertSprintAcceptsTaskChanges(mother.getSprint());

        if (mother.getRecurrence() != null || taskRecurrenceDao.existsByMotherTask_Id(mother.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00051);
        }

        int resolvedInterval = intervalValue != null ? intervalValue : 1;
        assertIntervalValue(resolvedInterval);

        int resolvedHorizon = horizon != null ? horizon : DEFAULT_HORIZON;
        assertHorizon(resolvedHorizon);

        TaskRecurrence recurrence = new TaskRecurrence(
            mother,
            actor,
            intervalUnit,
            resolvedInterval,
            endsAt,
            includeChildren,
            resolvedHorizon
        );
        taskRecurrenceDao.save(recurrence);

        mother.setRecurrence(recurrence);
        taskDao.save(mother);

        ensureHorizon(recurrence);
        return recurrence;
    }

    @Transactional
    public void ensureHorizon(TaskRecurrence recurrence) {
        if (!recurrence.isActive()) {
            return;
        }

        while (countOpenOccurrences(recurrence.getId()) < recurrence.getHorizon()) {
            if (!canSpawnNext(recurrence)) {
                break;
            }
            spawnNextFromMother(recurrence);
        }
    }

    public void onTaskFinished(Task task) {
        TaskRecurrence recurrence = task.getRecurrence();
        if (recurrence == null || !recurrence.isActive()) {
            return;
        }
        ensureHorizon(recurrence);
    }

    public Task spawnNextFromMother(TaskRecurrence recurrence) {
        Task mother = recurrence.getMotherTask();

        LocalDateTime nextDue = resolveNextDue(recurrence);
        if (recurrence.getEndsAt() != null && nextDue != null && nextDue.isAfter(recurrence.getEndsAt())) {
            throw new OperationException(EnumMessageOperation.OEX00054);
        }

        if (taskDao.existsTitleConflictOutsideSeries(mother.getSprint().getId(), mother.getTitle(), recurrence.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00032);
        }

        Task clone = new Task(
            mother.getUser(),
            mother.getSprint(),
            mother.getTitle(),
            mother.getDescription(),
            mother.getPriority()
        );
        clone.setGroup(mother.getGroup());
        clone.setStatus(EnumTaskStatus.LAUNCHED);
        clone.setRecurrence(recurrence);
        clone.setDueDate(nextDue);
        clone.setStartDate(resolveNextStart(recurrence, mother, nextDue));
        taskDao.save(clone);

        if (recurrence.isIncludeChildren()) {
            cloneChildrenTree(mother, clone, recurrence, recurrence.getUser());
        }

        return clone;
    }

    private boolean canSpawnNext(TaskRecurrence recurrence) {
        LocalDateTime nextDue = resolveNextDue(recurrence);
        if (recurrence.getEndsAt() == null) {
            return true;
        }
        if (nextDue == null) {
            return !LocalDateTime.now().isAfter(recurrence.getEndsAt());
        }
        return !nextDue.isAfter(recurrence.getEndsAt());
    }

    private long countOpenOccurrences(Long recurrenceId) {
        return taskDao.countOpenSeriesRoots(recurrenceId, CLOSED_STATUSES, EnumTaskDependencyType.CHILDREN);
    }

    private LocalDateTime resolveNextDue(TaskRecurrence recurrence) {
        LocalDateTime furthestDue = findSeriesRoots(recurrence.getId()).stream()
            .map(Task::getDueDate)
            .filter(d -> d != null)
            .max(LocalDateTime::compareTo)
            .orElse(null);

        if (furthestDue != null) {
            return advance(furthestDue, recurrence.getIntervalUnit(), recurrence.getIntervalValue());
        }

        Task mother = recurrence.getMotherTask();
        LocalDateTime anchor = mother.getDueDate() != null ? mother.getDueDate() : LocalDateTime.now();
        return advance(anchor, recurrence.getIntervalUnit(), recurrence.getIntervalValue());
    }

    private LocalDateTime resolveNextStart(TaskRecurrence recurrence, Task mother, LocalDateTime nextDue) {
        if (mother.getStartDate() == null) {
            return null;
        }

        LocalDateTime furthestStart = findSeriesRoots(recurrence.getId()).stream()
            .map(Task::getStartDate)
            .filter(d -> d != null)
            .max(LocalDateTime::compareTo)
            .orElse(mother.getStartDate());

        LocalDateTime nextStart = advance(furthestStart, recurrence.getIntervalUnit(), recurrence.getIntervalValue());
        if (nextDue != null && nextStart.isAfter(nextDue)) {
            return nextDue;
        }
        return nextStart;
    }

    private List<Task> findSeriesRoots(Long recurrenceId) {
        return taskDao.findByRecurrence_Id(recurrenceId).stream()
            .filter(task -> taskDependencyDao.findByTargetTask_IdAndType(task.getId(), EnumTaskDependencyType.CHILDREN).isEmpty())
            .toList();
    }

    private void cloneChildrenTree(Task sourceParent, Task targetParent, TaskRecurrence recurrence, User actor) {
        List<TaskDependency> children = taskDependencyDao.findByOriginTask_IdAndType(
            sourceParent.getId(),
            EnumTaskDependencyType.CHILDREN
        );

        for (TaskDependency link : children) {
            Task sourceChild = link.getTargetTask();
            Task clonedChild = cloneOccurrenceShell(sourceChild, recurrence);
            taskDao.save(clonedChild);

            TaskDependency clonedLink = new TaskDependency(
                targetParent,
                clonedChild,
                EnumTaskDependencyType.CHILDREN,
                actor
            );
            taskDependencyDao.save(clonedLink);

            cloneChildrenTree(sourceChild, clonedChild, recurrence, actor);
        }
    }

    private Task cloneOccurrenceShell(Task source, TaskRecurrence recurrence) {
        Task clone = new Task(
            source.getUser(),
            source.getSprint(),
            source.getTitle(),
            source.getDescription(),
            source.getPriority()
        );
        clone.setGroup(source.getGroup());
        clone.setStatus(EnumTaskStatus.LAUNCHED);
        clone.setRecurrence(recurrence);

        if (source.getDueDate() != null) {
            clone.setDueDate(advance(source.getDueDate(), recurrence.getIntervalUnit(), recurrence.getIntervalValue()));
        }
        if (source.getStartDate() != null) {
            clone.setStartDate(advance(source.getStartDate(), recurrence.getIntervalUnit(), recurrence.getIntervalValue()));
        }
        return clone;
    }

    private LocalDateTime advance(
        LocalDateTime from,
        EnumTaskRecurrenceInterval unit,
        int value
    ) {
        return switch (unit) {
            case DAY -> from.plusDays(value);
            case WEEK -> from.plusWeeks(value);
            case MONTH -> from.plusMonths(value);
        };
    }

    public static void assertIntervalValue(int intervalValue) {
        if (intervalValue < 1) {
            throw new OperationException(EnumMessageOperation.OEX00053);
        }
    }

    public static void assertHorizon(int horizon) {
        if (horizon < MIN_HORIZON || horizon > MAX_HORIZON) {
            throw new OperationException(EnumMessageOperation.OEX00052);
        }
    }
}
