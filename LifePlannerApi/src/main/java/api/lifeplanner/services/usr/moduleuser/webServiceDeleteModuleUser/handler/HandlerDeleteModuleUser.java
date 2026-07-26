package api.lifeplanner.services.usr.moduleuser.webServiceDeleteModuleUser.handler;

import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.usr.moduleuser.webServiceDeleteModuleUser.structures.RequestDeleteModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServiceDeleteModuleUser.structures.ResponseDeleteModuleUser;
import org.springframework.stereotype.Service;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Event handler for DELETE ModuleUser (Usr) endpoint. Loads the link, deletes with {@link ModuleUserDao}, returns the previous state; throws OperationException if not found.
 */

@Service
public class HandlerDeleteModuleUser {

    private final ModuleUserDao moduleUserDao;

    public HandlerDeleteModuleUser(ModuleUserDao moduleUserDao) {
        this.moduleUserDao = moduleUserDao;
    }

    public ResponseDeleteModuleUser execute(RequestDeleteModuleUser request) {

        ModuleUser moduleUser = moduleUserDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00008));

        moduleUserDao.delete(moduleUser);
        return new ResponseDeleteModuleUser(moduleUser);
    }
}
