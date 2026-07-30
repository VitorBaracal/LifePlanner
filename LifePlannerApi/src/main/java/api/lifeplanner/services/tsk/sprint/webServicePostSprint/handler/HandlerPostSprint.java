package api.lifeplanner.services.tsk.sprint.webServicePostSprint.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.dao.modules.usr.GroupMemberDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintStatus;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.shared.SystemUtils;
import api.lifeplanner.services.tsk.sprint.webServicePostSprint.structures.RequestPostSprint;
import api.lifeplanner.services.tsk.sprint.webServicePostSprint.structures.ResponsePostSprint;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for POST Sprint (Tsk) endpoint. Validates input, resolves User, auto-assigns the caller's group if they belong to one, and persists the entity; completedAt is not set on create (remains null).
 */

@Service
public class HandlerPostSprint {

    private final EffectiveUserService effectiveUserService;
    private final SprintDao sprintDao;
    private final GroupMemberDao groupMemberDao;

    public HandlerPostSprint(EffectiveUserService effectiveUserService, SprintDao sprintDao, GroupMemberDao groupMemberDao) {
        this.effectiveUserService = effectiveUserService;
        this.sprintDao = sprintDao;
        this.groupMemberDao = groupMemberDao;
    }

    @Transactional
    public ResponsePostSprint execute(RequestPostSprint request, User caller) {

        User user = effectiveUserService.resolveOwner(caller, request.getUserId());

        String trimmedName = request.getName().trim();
        if (sprintDao.existsByUserIdAndNameIgnoreCase(user.getId(), trimmedName)) {
            throw new OperationException(EnumMessageOperation.OEX00017);
        }

        SystemUtils.ScheduleDateTimes schedule = SystemUtils.requireValidScheduleForCreate(
            request.getStartDate(),
            request.getDueDate()
        );

        EnumSprintPriority priority = EnumSprintPriority.valueOf(request.getPriority().toUpperCase());
        String description = request.getDescription().trim();

        Sprint sprint = new Sprint(user, trimmedName, description, priority);

        groupMemberDao.findByUserId(user.getId())
            .ifPresent(membership -> sprint.setGroup(membership.getGroup()));

        if (request.getStatus() != null) {
            sprint.setStatus(EnumSprintStatus.valueOf(request.getStatus().toUpperCase()));
        }

        sprint.setStartDate(schedule.startDate());
        sprint.setDueDate(schedule.dueDate());
        sprint.setCompletedAt(null);

        sprintDao.save(sprint);
        return new ResponsePostSprint(sprint);
    }
}
