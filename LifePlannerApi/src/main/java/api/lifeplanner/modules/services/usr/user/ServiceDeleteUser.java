package api.lifeplanner.modules.services.usr.user;

import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.user.delete.structures.RequestDeleteUser;
import api.lifeplanner.modules.endpoints.usr.user.delete.structures.ResponseDeleteUser;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.OperationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Business service that deletes a user after verifying it exists.
 */

@Service
public class ServiceDeleteUser {

    private final UserDao userDao;

    public ServiceDeleteUser(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional
    public ResponseDeleteUser execute(RequestDeleteUser request) {

        User user = userDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        userDao.delete(user);
        return new ResponseDeleteUser(user);
    }
}
