package api.lifeplanner.services.tsk.sprint.webServicePutSprint.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.shared.SystemUtils;
import api.lifeplanner.services.tsk.sprint.webServicePutSprint.structures.RequestPutSprint;
import api.lifeplanner.services.tsk.sprint.webServicePutSprint.structures.ResponsePutSprint;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for PUT Sprint (Tsk) endpoint. Updates the Sprint; group association is immutable after creation. When status transitions to FINISHED, completedAt is set; when leaving FINISHED, it is cleared.
 */

@Service
public class HandlerPutSprint {

    private final SprintDao sprintDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerPutSprint(SprintDao sprintDao, EffectiveUserService effectiveUserService) {
        this.sprintDao = sprintDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponsePutSprint execute(RequestPutSprint request, User caller) {

        Sprint sprint = sprintDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00012));

        effectiveUserService.assertSprintAccess(caller, sprint);

        EnumSprintStatus statusBefore = sprint.getStatus();

        if (request.getName() != null) {
            String trimmedName = request.getName().trim();
            if (sprintDao.existsByUserIdAndNameIgnoreCaseAndIdNot(sprint.getUser().getId(), trimmedName, sprint.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00017);
            }
            sprint.setName(trimmedName);
        }

        if (request.getDescription() != null) {
            sprint.setDescription(request.getDescription().trim());
        }

        if (request.getPriority() != null) {
            sprint.setPriority(EnumSprintPriority.valueOf(request.getPriority().toUpperCase()));
        }

        SystemUtils.ScheduleDateTimes schedule = SystemUtils.requireValidScheduleForUpdate(
            request.getStartDate(),
            request.getDueDate(),
            sprint.getStartDate(),
            sprint.getDueDate()
        );

        if (request.getStartDate() != null) {
            sprint.setStartDate(schedule.startDate());
        }

        if (request.getDueDate() != null) {
            sprint.setDueDate(schedule.dueDate());
        }

        if (request.getStatus() != null) {
            sprint.setStatus(EnumSprintStatus.valueOf(request.getStatus().toUpperCase()));
        }

        EnumSprintStatus statusAfter = sprint.getStatus();

        if (statusAfter == EnumSprintStatus.FINISHED && statusBefore != EnumSprintStatus.FINISHED) {
            sprint.setCompletedAt(LocalDateTime.now());
        } else if (statusAfter != EnumSprintStatus.FINISHED && statusBefore == EnumSprintStatus.FINISHED) {
            sprint.setCompletedAt(null);
        }

        sprintDao.save(sprint);
        return new ResponsePutSprint(sprint);
    }
}
