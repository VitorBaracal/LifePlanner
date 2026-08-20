package api.lifeplanner.modules.endpoints.sys.tag.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.sys.tag.get.structures.RequestGetTag;
import api.lifeplanner.modules.endpoints.sys.tag.get.structures.ResponseGetTag;
import api.lifeplanner.modules.filters.sys.FiltersTag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for GET Tag (Sys) endpoint. Uses {@link FiltersTag} for filter specs and {@link TagDao} for pagination.
 */

@Service
public class HandlerGetTag {

    private final TagDao tagDao;
    private final FiltersTag filtersTag;

    public HandlerGetTag(TagDao tagDao, FiltersTag filtersTag) {
        this.tagDao = tagDao;
        this.filtersTag = filtersTag;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTag> execute(RequestGetTag request, User caller) {
        return SpecBuilder.findAll(
            tagDao,
            filtersTag.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetTag::new);
    }
}
