package api.lifeplanner.services.sys.tag.webServicePutTag.handler;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.sys.ModuleDao;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Module;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.sys.tag.webServicePutTag.structures.RequestPutTag;
import api.lifeplanner.services.sys.tag.webServicePutTag.structures.ResponsePutTag;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Event handler for PUT Tag (Sys) endpoint. Updates the Tag, enforces name uniqueness per user and module, throws OperationException on business rule violations.
 */

@Service
public class HandlerPutTag {

    private final EffectiveUserService effectiveUserService;
    private final ModuleDao moduleDao;
    private final TagDao tagDao;

    public HandlerPutTag(EffectiveUserService effectiveUserService, ModuleDao moduleDao, TagDao tagDao) {
        this.effectiveUserService = effectiveUserService;
        this.moduleDao = moduleDao;
        this.tagDao = tagDao;
    }

    @Transactional
    public ResponsePutTag execute(RequestPutTag request, User caller) {

        Tag tag = tagDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00010));

        effectiveUserService.assertTagAccess(caller, tag);

        if (request.getName() != null || request.getModuleId() != null) {

            String newName = request.getName() != null ? request.getName().trim() : tag.getName();
            Long newModuleId = request.getModuleId() != null
                ? request.getModuleId()
                : (tag.getModule() != null ? tag.getModule().getId() : null);

            if (newModuleId == null) {
                if (tagDao.existsByUserIdAndNameIgnoreCaseAndModuleIsNullAndIdNot(tag.getUser().getId(), newName, tag.getId())) {
                    throw new OperationException(EnumMessageOperation.OEX00011);
                }
            } else {
                if (tagDao.existsByUserIdAndNameIgnoreCaseAndModuleIdAndIdNot(tag.getUser().getId(), newName, newModuleId, tag.getId())) {
                    throw new OperationException(EnumMessageOperation.OEX00011);
                }
            }
        }

        if (request.getName() != null) {
            tag.setName(request.getName().trim());
        }
        if (request.getColor() != null) {
            tag.setColor(request.getColor());
        }
        if (request.getModuleId() != null) {
            Module module = moduleDao.findById(request.getModuleId())
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00007, request.getModuleId()));
            tag.setModule(module);
        }

        tagDao.save(tag);
        return new ResponsePutTag(tag);
    }
}
