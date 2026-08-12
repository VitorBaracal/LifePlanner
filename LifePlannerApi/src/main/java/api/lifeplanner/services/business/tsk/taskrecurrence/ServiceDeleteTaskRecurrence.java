package api.lifeplanner.services.business.tsk.taskrecurrence;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.dao.modules.tsk.TaskRecurrenceDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskrecurrence.delete.structures.RequestDeleteTaskRecurrence;
import api.lifeplanner.services.core.tsk.taskrecurrence.delete.structures.ResponseDeleteTaskRecurrence;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Business service that deletes a recurrence series and clears links on related tasks.
 */

@Service
public class ServiceDeleteTaskRecurrence {

    private final TaskRecurrenceDao taskRecurrenceDao;
    private final TaskDao taskDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTaskRecurrence(
        TaskRecurrenceDao taskRecurrenceDao,
        TaskDao taskDao,
        EffectiveUserService effectiveUserService
    ) {
        this.taskRecurrenceDao = taskRecurrenceDao;
        this.taskDao = taskDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTaskRecurrence execute(RequestDeleteTaskRecurrence request, User caller) {

        TaskRecurrence recurrence = taskRecurrenceDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00050));

        effectiveUserService.assertTaskAccess(caller, recurrence.getMotherTask());

        ResponseDeleteTaskRecurrence response = new ResponseDeleteTaskRecurrence(recurrence);

        List<Task> seriesTasks = taskDao.findByRecurrence_Id(recurrence.getId());
        for (Task task : seriesTasks) {
            task.setRecurrence(null);
        }
        taskDao.saveAll(seriesTasks);

        taskRecurrenceDao.delete(recurrence);

        return response;
    }
}
