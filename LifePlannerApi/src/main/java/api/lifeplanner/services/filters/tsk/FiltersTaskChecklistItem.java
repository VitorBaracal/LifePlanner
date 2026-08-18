package api.lifeplanner.services.filters.tsk;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistItemDao;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklistItem;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.tsk.taskChecklistItem.get.structures.RequestGetTaskChecklistItem;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Builds JPA {@link Specification} filters for GET TaskChecklistItem from {@link RequestGetTaskChecklistItem}, including caller scope.
 */

@Component
public class FiltersTaskChecklistItem {

    private final EffectiveUserService effectiveUserService;

    public FiltersTaskChecklistItem(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<TaskChecklistItem> build(RequestGetTaskChecklistItem request, User caller) {

        Specification<TaskChecklistItem> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            TaskChecklistItemDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TaskChecklistItemDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getChecklist(), TaskChecklistItemDao::selectWhereChecklistId);
        spec = SpecBuilder.applyAny(spec, request.getTitle(), TaskChecklistItemDao::selectWhereTitle);
        spec = SpecBuilder.applyAny(spec, request.getChecked(), TaskChecklistItemDao::selectWhereChecked);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TaskChecklistItemDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TaskChecklistItemDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
