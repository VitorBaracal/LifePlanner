package api.lifeplanner.services.filters.sys;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.sys.tag.get.structures.RequestGetTag;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Builds JPA {@link Specification} filters for GET Tag from {@link RequestGetTag}, including caller scope.
 */

@Component
public class FiltersTag {

    private final EffectiveUserService effectiveUserService;

    public FiltersTag(EffectiveUserService effectiveUserService) {
        this.effectiveUserService = effectiveUserService;
    }

    public Specification<Tag> build(RequestGetTag request, User caller) {

        Specification<Tag> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(
            spec,
            effectiveUserService.resolveListFilterUserIds(caller, request.getUser()),
            TagDao::selectWhereUserId
        );

        spec = SpecBuilder.applyAny(spec, request.getId(), TagDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getModule(), TagDao::selectWhereModuleId);
        spec = SpecBuilder.applyAny(spec, request.getName(), TagDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getColor(), TagDao::selectWhereColor);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TagDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TagDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
