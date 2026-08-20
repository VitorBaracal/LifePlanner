package api.lifeplanner.modules.services.usr.moduleUser;

import api.lifeplanner.models.dao.modules.sys.ModuleDao;
import api.lifeplanner.models.dao.modules.usr.ModuleUserDao;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.sys.Module;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures.RequestPostModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures.ResponsePostModuleUser;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Business service that links a user to one or more modules, skipping already linked pairs.
 */

@Service
public class ServiceCreateModuleUser {

    private final UserDao userDao;
    private final ModuleDao moduleDao;
    private final ModuleUserDao moduleUserDao;

    public ServiceCreateModuleUser(UserDao userDao, ModuleDao moduleDao, ModuleUserDao moduleUserDao) {
        this.userDao = userDao;
        this.moduleDao = moduleDao;
        this.moduleUserDao = moduleUserDao;
    }

    @Transactional
    public List<ResponsePostModuleUser> execute(RequestPostModuleUser request) {

        User user = userDao.findById(request.getUser())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        List<ResponsePostModuleUser> response = new ArrayList<>();

        for (Long moduleId : request.getModules()) {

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
