package api.lifeplanner.services.sys.tag.webServicePostTag.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.sys.ModuleDao;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Module;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.sys.tag.webServicePostTag.structures.RequestPostTag;
import api.lifeplanner.services.sys.tag.webServicePostTag.structures.ResponsePostTag;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for POST Tag (Sys) endpoint. Validates input, resolves User and optional Module, persists the entity, throws OperationException on business rule violations.
 */

@Service
public class HandlerPostTag {

    private final EffectiveUserService effectiveUserService;
    private final ModuleDao moduleDao;
    private final TagDao tagDao;

    public HandlerPostTag(EffectiveUserService effectiveUserService, ModuleDao moduleDao, TagDao tagDao) {
        this.effectiveUserService = effectiveUserService;
        this.moduleDao = moduleDao;
        this.tagDao = tagDao;
    }

    @Transactional
    public ResponsePostTag execute(RequestPostTag request, User caller) {

        User user = effectiveUserService.resolveOwner(caller, request.getUserId());

        Module module = null;
        if (request.getModuleId() != null) {
            module = moduleDao.findById(request.getModuleId())
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00007, request.getModuleId()));
        }

        String name = request.getName().trim();
        if (request.getModuleId() == null) {
            if (tagDao.existsByUserIdAndNameIgnoreCaseAndModuleIsNull(user.getId(), name)) {
                throw new OperationException(EnumMessageOperation.OEX00011);
            }
        } else {
            if (tagDao.existsByUserIdAndNameIgnoreCaseAndModuleId(user.getId(), name, request.getModuleId())) {
                throw new OperationException(EnumMessageOperation.OEX00011);
            }
        }

        String color = request.getColor().trim();

        Tag tag = new Tag(user, name, color);
        tag.setModule(module);

        tagDao.save(tag);
        return new ResponsePostTag(tag);
    }
}
