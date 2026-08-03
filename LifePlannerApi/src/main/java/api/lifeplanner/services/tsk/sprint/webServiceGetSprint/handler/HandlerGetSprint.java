package api.lifeplanner.services.tsk.sprint.webServiceGetSprint.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintStatus;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.structures.RequestGetSprint;
import api.lifeplanner.services.tsk.sprint.webServiceGetSprint.structures.ResponseGetSprint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for GET Sprint (Tsk) endpoint. Uses {@link SprintDao} with {@link SpecBuilder} and date axes; scopes non-admin callers via {@link EffectiveUserService}.
 */

@Service
public class HandlerGetSprint {

    private final SprintDao sprintDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerGetSprint(SprintDao sprintDao, EffectiveUserService effectiveUserService) {
        this.sprintDao = sprintDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetSprint> execute(RequestGetSprint request, User caller) {

        Specification<Sprint> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUserId()),
            SprintDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), SprintDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getGroupId(), SprintDao::selectWhereGroupId);
        spec = SpecBuilder.applyAny(spec, request.getName(), SprintDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), s -> SprintDao.selectWhereStatus(EnumSprintStatus.valueOf(s.toUpperCase())));
        spec = SpecBuilder.applyAny(spec, request.getPriority(), p -> SprintDao.selectWherePriority(EnumSprintPriority.valueOf(p.toUpperCase())));
        spec = SpecBuilder.applyIf(spec, request.getStartDate(), SprintDao::selectWhereStartDate);
        spec = SpecBuilder.applyIf(spec, request.getDueDate(), SprintDao::selectWhereDueDate);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, SprintDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, SprintDao.UPDATED_DATE_AXIS);

        return SpecBuilder.findAll(sprintDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(ResponseGetSprint::new);
    }
}
