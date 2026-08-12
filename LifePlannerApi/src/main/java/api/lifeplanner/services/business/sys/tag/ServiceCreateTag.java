package api.lifeplanner.services.business.sys.tag;

import api.lifeplanner.controllers.middlewares.security.EffectiveUserService;
import api.lifeplanner.models.dao.modules.sys.ModuleDao;
import api.lifeplanner.models.dao.modules.sys.TagDao;
import api.lifeplanner.models.entities.modules.sys.Module;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.sys.tag.post.structures.RequestPostTag;
import api.lifeplanner.services.core.sys.tag.post.structures.ResponsePostTag;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: Business service that creates a Tag for the resolved owner, with optional module and uniqueness checks.
 */

@Service
public class ServiceCreateTag {

    private final EffectiveUserService effectiveUserService;
    private final ModuleDao moduleDao;
    private final TagDao tagDao;

    public ServiceCreateTag(EffectiveUserService effectiveUserService, ModuleDao moduleDao, TagDao tagDao) {
        this.effectiveUserService = effectiveUserService;
        this.moduleDao = moduleDao;
        this.tagDao = tagDao;
    }

    @Transactional
    public ResponsePostTag execute(RequestPostTag request, User caller) {

        User user = effectiveUserService.resolveOwner(caller, request.getUser());

        Module module = null;
        if (request.getModule() != null) {
            module = moduleDao.findById(request.getModule())
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00007, request.getModule()));
        }

        String name = request.getName().trim();
        if (request.getModule() == null) {
            if (tagDao.existsByUserIdAndNameIgnoreCaseAndModuleIsNull(user.getId(), name)) {
                throw new OperationException(EnumMessageOperation.OEX00011);
            }
        } else {
            if (tagDao.existsByUserIdAndNameIgnoreCaseAndModuleId(user.getId(), name, request.getModule())) {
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
