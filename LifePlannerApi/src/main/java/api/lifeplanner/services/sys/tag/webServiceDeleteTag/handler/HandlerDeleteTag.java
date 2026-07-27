package api.lifeplanner.services.sys.tag.webServiceDeleteTag.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.sys.tag.webServiceDeleteTag.structures.RequestDeleteTag;
import api.lifeplanner.services.sys.tag.webServiceDeleteTag.structures.ResponseDeleteTag;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for DELETE Tag (Sys) endpoint. Loads the Tag by id, deletes it, and returns the previous state; throws OperationException if not found.
 */

@Service
public class HandlerDeleteTag {

    private final TagDao tagDao;
    private final EffectiveUserService effectiveUserService;

    public HandlerDeleteTag(TagDao tagDao, EffectiveUserService effectiveUserService) {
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
