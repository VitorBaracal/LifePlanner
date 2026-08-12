package api.lifeplanner.shared.utils.modules;

import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.dao.modules.tsk.TaskTagDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;

import java.util.List;
import java.util.Optional;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Static utility methods for CHILDREN {@link TaskDependency} validation and business logic.
 */

public final class TaskDependencyUtils {

    private TaskDependencyUtils() {
    }

    /**
     * Rejects when {@code origin} and {@code target} are not in the same sprint and owned by the same user.
     *
     * @throws OperationException OEX00049
     */
    public static void assertSameSprintAndUser(Task origin, Task target) {
        if (!origin.getSprint().getId().equals(target.getSprint().getId())
            || !origin.getUser().getId().equals(target.getUser().getId())) {
            throw new OperationException(EnumMessageOperation.OEX00049);
        }
    }

    /**
     * Rejects when {@code origin} is already {@link EnumTaskStatus#FINISHED}.
     *
     * @throws OperationException OEX00034
     */
    public static void assertOriginNotFinished(Task origin) {
        if (EnumTaskStatus.FINISHED == origin.getStatus()) {
            throw new OperationException(EnumMessageOperation.OEX00034);
        }
    }

    /**
     * Rejects when {@code target} already has a CHILDREN parent.
     *
     * @throws OperationException OEX00045
     */
    public static void assertSingleParent(TaskDependencyDao taskDependencyDao, Long targetTaskId) {
        if (taskDependencyDao.existsByTargetTask_IdAndType(targetTaskId, EnumTaskDependencyType.CHILDREN)) {
            throw new OperationException(EnumMessageOperation.OEX00045);
        }
    }

    /**
     * Rejects a CHILDREN link that would create a cycle (self-reference or target is ancestor of origin).
     *
     * @throws OperationException OEX00046
     */
    public static void assertNoChildrenCycle(TaskDependencyDao taskDependencyDao, Long originTaskId, Long targetTaskId) {
        if (originTaskId.equals(targetTaskId)) {
            throw new OperationException(EnumMessageOperation.OEX00046);
        }

        Long current = originTaskId;
        while (current != null) {
            Optional<TaskDependency> parentLink = taskDependencyDao.findByTargetTask_IdAndType(current, EnumTaskDependencyType.CHILDREN);
            if (parentLink.isEmpty()) {
                break;
            }
            Long parentId = parentLink.get().getOriginTask().getId();
            if (parentId.equals(targetTaskId)) {
                throw new OperationException(EnumMessageOperation.OEX00046);
            }
            current = parentId;
        }
    }

    /**
     * Rejects updating {@code task} when any CHILDREN ancestor is {@link EnumTaskStatus#FINISHED}.
     *
     * @throws OperationException OEX00038
     */
    public static void assertNoFinishedChildrenAncestor(TaskDependencyDao taskDependencyDao, Long taskId) {
        Long current = taskId;
        while (current != null) {
            Optional<TaskDependency> parentLink = taskDependencyDao.findByTargetTask_IdAndType(current, EnumTaskDependencyType.CHILDREN);
            if (parentLink.isEmpty()) {
                break;
            }
            Task parent = parentLink.get().getOriginTask();
            if (EnumTaskStatus.FINISHED == parent.getStatus()) {
                throw new OperationException(EnumMessageOperation.OEX00038);
            }
            current = parent.getId();
        }
    }

    /**
     * Rejects finishing {@code taskId} when any CHILDREN descendant is still pending or in progress.
     *
     * @throws OperationException OEX00037
     */
    public static void assertCanFinish(
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao,
        Long taskId
    ) {
        Task task = taskDao.findById(taskId)
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));

        assertCanFinishChildrenSubtree(taskDao, taskDependencyDao, task);
    }

    private static void assertCanFinishChildrenSubtree(
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao,
        Task task
    ) {
        List<TaskDependency> childLinks = taskDependencyDao.findByOriginTask_IdAndType(task.getId(), EnumTaskDependencyType.CHILDREN);
        for (TaskDependency childLink : childLinks) {
            Task child = childLink.getTargetTask();
            if (!isChildResolvedForParentFinish(child.getStatus())) {
                throw new OperationException(EnumMessageOperation.OEX00037);
            }
            assertCanFinishChildrenSubtree(taskDao, taskDependencyDao, child);
        }
    }

    private static boolean isChildResolvedForParentFinish(EnumTaskStatus status) {
        return EnumTaskStatus.FINISHED == status || EnumTaskStatus.CANCELLED == status;
    }

    /**
     * Removes CHILDREN links from {@code parentTaskId} to its direct children (children remain in the sprint).
     */
    public static void detachDirectChildren(TaskDependencyDao taskDependencyDao, Long parentTaskId) {
        List<TaskDependency> childLinks = taskDependencyDao.findByOriginTask_IdAndType(parentTaskId, EnumTaskDependencyType.CHILDREN);
        deleteDependencies(taskDependencyDao, childLinks);
    }

    /**
     * Deletes {@code taskId} and its CHILDREN subtree (deepest nodes first).
     */
    public static void deleteCascadeChildren(
        TaskDao taskDao,
        TaskDependencyDao taskDependencyDao,
        TaskTagDao taskTagDao,
        Long taskId
    ) {
        List<TaskDependency> childLinks = taskDependencyDao.findByOriginTask_IdAndType(taskId, EnumTaskDependencyType.CHILDREN);
        for (TaskDependency childLink : childLinks) {
            deleteCascadeChildren(taskDao, taskDependencyDao, taskTagDao, childLink.getTargetTask().getId());
        }

        deleteAllDependenciesForTask(taskDependencyDao, taskId);
        taskTagDao.deleteByTask_Id(taskId);
        taskDao.deleteById(taskId);
    }

    /**
     * Deletes every dependency row where {@code taskId} is origin or target.
     */
    public static void deleteAllDependenciesForTask(TaskDependencyDao taskDependencyDao, Long taskId) {
        List<TaskDependency> dependencies = taskDependencyDao.findAllByOriginTask_IdInOrTargetTask_IdIn(List.of(taskId));
        deleteDependencies(taskDependencyDao, dependencies);
    }

    /**
     * Deletes dependency rows.
     */
    public static void deleteDependencies(TaskDependencyDao taskDependencyDao, List<TaskDependency> dependencies) {
        taskDependencyDao.deleteAll(dependencies);
    }

    /**
     * Validates a new CHILDREN dependency before persist.
     */
    public static void assertValidNewDependency(
        TaskDependencyDao taskDependencyDao,
        Task origin,
        Task target,
        EnumTaskDependencyType type
    ) {
        assertSameSprintAndUser(origin, target);

        if (origin.getId().equals(target.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00046);
        }

        if (taskDependencyDao.existsByOriginTask_IdAndTargetTask_IdAndType(origin.getId(), target.getId(), type)) {
            throw new OperationException(EnumMessageOperation.OEX00044);
        }

        assertOriginNotFinished(origin);
        assertSingleParent(taskDependencyDao, target.getId());
        assertNoChildrenCycle(taskDependencyDao, origin.getId(), target.getId());
    }
}
