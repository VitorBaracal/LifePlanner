package api.lifeplanner.services.sys.tag.webServiceGetTag.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.sys.tag.webServiceGetTag.structures.RequestGetTag;
import api.lifeplanner.services.sys.tag.webServiceGetTag.structures.ResponseGetTag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for GET Tag (Sys) endpoint. Uses {@link TagDao} with {@link SpecBuilder} and date axes; scopes non-admin callers via {@link EffectiveUserService}.
 */

@Service
public class HandlerGetTag {

    private final TagDao tagDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerGetTag(TagDao tagDao, EffectiveUserService effectiveUserService) {
        this.tagDao = tagDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTag> execute(RequestGetTag request, User caller) {

        Specification<Tag> spec = (root, query, cb) -> cb.conjunction();

        Long filterUserId = effectiveUserService.resolveListFilterUserId(caller, request.getUserId());
        spec = SpecBuilder.applyIf(spec, filterUserId, TagDao::selectWhereUserId);

        spec = SpecBuilder.applyIf(spec, request.getId(), TagDao::selectWhereId);
        spec = SpecBuilder.applyIf(spec, request.getModuleId(), TagDao::selectWhereModuleId);
        spec = SpecBuilder.applyIf(spec, request.getName(), TagDao::selectWhereName);
        spec = SpecBuilder.applyIf(spec, request.getColor(), TagDao::selectWhereColor);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, TagDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, TagDao.UPDATED_DATE_AXIS);

        return SpecBuilder.findAll(tagDao, spec, request.getPagination(), Sort.by("id").ascending())
            .map(ResponseGetTag::new);
    }
}
