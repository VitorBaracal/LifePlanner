package api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.handler;

import api.lifeplanner.models.dao.modules.sys.ModuleDao;
import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.sys.Module;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.structures.RequestPostModuleUser;
import api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.structures.ResponsePostModuleUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Event handler for POST ModuleUser (Usr) endpoint. Resolves User and Module with {@link UserDao} and {@link ModuleDao}, creates rows with {@link ModuleUserDao}, throws OperationException on business rule violations.
 */

@Service
public class HandlerPostModuleUser {

    private final UserDao userDao;
    private final ModuleDao moduleDao;
    private final ModuleUserDao moduleUserDao;

    public HandlerPostModuleUser(UserDao userDao, ModuleDao moduleDao, ModuleUserDao moduleUserDao) {
        this.userDao = userDao;
        this.moduleDao = moduleDao;
        this.moduleUserDao = moduleUserDao;
    }

    @Transactional
    public List<ResponsePostModuleUser> execute(RequestPostModuleUser request) {

        User user = userDao.findById(request.getUserId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        List<ResponsePostModuleUser> response = new ArrayList<>();

        for (Long moduleId : request.getModulesId()) {

            Module module = moduleDao.findById(moduleId)
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00007, moduleId));

            // Ignore already linked modules, partial linking allowed
            if (moduleUserDao.existsByUserIdAndModuleId(user.getId(), module.getId())) {
                continue;
            }

            ModuleUser moduleUser = new ModuleUser(user, module);
            moduleUserDao.save(moduleUser);

            response.add(new ResponsePostModuleUser(moduleUser));
        }

        if (response.isEmpty()) {
            throw new OperationException(EnumMessageOperation.OEX00009);
        }

        return response;
    }
}
