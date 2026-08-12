package api.lifeplanner.services.filters.tsk;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.sprint.get.structures.RequestGetSprint;
import api.lifeplanner.shared.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.shared.enums.modules.tsk.EnumSprintStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Builds JPA {@link Specification} filters for GET Sprint from {@link RequestGetSprint}, including caller scope.
 */

@Component
public class FiltersSprint {

    private final EffectiveUserService effectiveUserService;

    public FiltersSprint(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<Sprint> build(RequestGetSprint request, User caller) {

        Specification<Sprint> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            SprintDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), SprintDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getGroup(), SprintDao::selectWhereGroupId);
        spec = SpecBuilder.applyAny(spec, request.getName(), SprintDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), s -> SprintDao.selectWhereStatus(EnumSprintStatus.valueOf(s.toUpperCase())));
        spec = SpecBuilder.applyAny(spec, request.getPriority(), p -> SprintDao.selectWherePriority(EnumSprintPriority.valueOf(p.toUpperCase())));
        spec = SpecBuilder.applyIf(spec, request.getStartDate(), SprintDao::selectWhereStartDate);
        spec = SpecBuilder.applyIf(spec, request.getDueDate(), SprintDao::selectWhereDueDate);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, SprintDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, SprintDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
