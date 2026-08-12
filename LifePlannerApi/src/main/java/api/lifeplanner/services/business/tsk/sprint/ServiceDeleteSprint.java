package api.lifeplanner.services.business.tsk.sprint;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.sprint.delete.structures.RequestDeleteSprint;
import api.lifeplanner.services.core.tsk.sprint.delete.structures.ResponseDeleteSprint;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Business service that deletes a sprint after access checks.
 */

@Service
public class ServiceDeleteSprint {

    private final SprintDao sprintDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteSprint(SprintDao sprintDao, EffectiveUserService effectiveUserService) {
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
