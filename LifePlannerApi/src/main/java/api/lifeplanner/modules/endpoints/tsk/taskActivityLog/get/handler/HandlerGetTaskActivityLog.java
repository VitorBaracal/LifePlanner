package api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.handler;

import api.lifeplanner.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskActivityLogDao;
import api.lifeplanner.models.dao.modules.tsk.TaskDao;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskActivityLog;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures.RequestGetTaskActivityLog;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures.ResponseGetTaskActivityLog;
import api.lifeplanner.modules.filters.tsk.FiltersTaskActivityLog;
import api.lifeplanner.modules.services.tsk.taskActivity.support.TaskActivityLogService;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Description: Event handler for GET TaskActivityLog (Tsk). Asserts task access then lists the timeline.
 */

@Service
public class HandlerGetTaskActivityLog {

    private final TaskDao taskDao;
    private final TaskActivityLogDao taskActivityLogDao;
    private final FiltersTaskActivityLog filtersTaskActivityLog;
    private final EffectiveUserService effectiveUserService;
    private final TaskActivityLogService taskActivityLogService;

    public HandlerGetTaskActivityLog(
        TaskDao taskDao,
        TaskActivityLogDao taskActivityLogDao,
        FiltersTaskActivityLog filtersTaskActivityLog,
        EffectiveUserService effectiveUserService,
        TaskActivityLogService taskActivityLogService
    ) {
        this.taskDao = taskDao;
        this.taskActivityLogDao = taskActivityLogDao;
        this.filtersTaskActivityLog = filtersTaskActivityLog;
        this.effectiveUserService = effectiveUserService;
        this.taskActivityLogService = taskActivityLogService;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskActivityLog> execute(RequestGetTaskActivityLog request, User caller) {

        for (Long taskId : request.getTask().values()) {
            Task task = taskDao.findById(taskId)
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00035));
            effectiveUserService.assertTaskAccess(caller, task);
        }

        Page<TaskActivityLog> page = SpecBuilder.findAll(
            taskActivityLogDao,
            filtersTaskActivityLog.build(request),
            request.getPagination(),
            Sort.by(Sort.Order.desc("createdAt"), Sort.Order.desc("id"))
        );

        return page.map(log -> new ResponseGetTaskActivityLog(
            log,
            taskActivityLogService.readChanges(log.getChanges()),
            taskActivityLogService.readContext(log.getContext())
        ));
    }
}
