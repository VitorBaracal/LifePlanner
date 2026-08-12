package api.lifeplanner.services.business.sys.tag;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.sys.tag.delete.structures.RequestDeleteTag;
import api.lifeplanner.services.core.sys.tag.delete.structures.ResponseDeleteTag;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Business service that deletes a Tag after access checks and returns the previous state.
 */

@Service
public class ServiceDeleteTag {

    private final TagDao tagDao;
    private final EffectiveUserService effectiveUserService;

    public ServiceDeleteTag(TagDao tagDao, EffectiveUserService effectiveUserService) {
        this.tagDao = tagDao;
        this.effectiveUserService = effectiveUserService;
    }

    @Transactional
    public ResponseDeleteTag execute(RequestDeleteTag request, User caller) {

        Tag tag = tagDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00010));

        effectiveUserService.assertTagAccess(caller, tag);

        tagDao.delete(tag);
        return new ResponseDeleteTag(tag);
    }
}
