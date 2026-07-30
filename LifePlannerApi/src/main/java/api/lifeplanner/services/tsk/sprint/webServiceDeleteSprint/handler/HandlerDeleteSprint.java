package api.lifeplanner.services.tsk.sprint.webServiceDeleteSprint.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.tsk.sprint.webServiceDeleteSprint.structures.RequestDeleteSprint;
import api.lifeplanner.services.tsk.sprint.webServiceDeleteSprint.structures.ResponseDeleteSprint;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for DELETE Sprint (Tsk) endpoint. Loads the Sprint by id, deletes it, and returns the previous state; throws OperationException if not found.
 */

@Service
public class HandlerDeleteSprint {

    private final SprintDao sprintDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerDeleteSprint(SprintDao sprintDao, EffectiveUserService effectiveUserService) {
        this.sprintDao = sprintDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteSprint execute(RequestDeleteSprint request, User caller) {

        Sprint sprint = sprintDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00012));

        effectiveUserService.assertSprintAccess(caller, sprint);

        sprintDao.delete(sprint);
        return new ResponseDeleteSprint(sprint);
    }
}
