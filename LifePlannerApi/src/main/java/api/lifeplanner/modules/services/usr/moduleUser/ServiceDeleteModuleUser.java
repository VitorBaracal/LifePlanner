package api.lifeplanner.modules.services.usr.moduleUser;

import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.structures.RequestDeleteModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.structures.ResponseDeleteModuleUser;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Business service that removes a User–Module link after verifying it exists.
 */

@Service
public class ServiceDeleteModuleUser {

    private final ModuleUserDao moduleUserDao;

    public ServiceDeleteModuleUser(ModuleUserDao moduleUserDao) {
        this.moduleUserDao = moduleUserDao;
    }

    @Transactional
    public ResponseDeleteModuleUser execute(RequestDeleteModuleUser request) {

        ModuleUser moduleUser = moduleUserDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00008));

        moduleUserDao.delete(moduleUser);
        return new ResponseDeleteModuleUser(moduleUser);
    }
}
