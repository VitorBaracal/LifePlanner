package api.lifeplanner.services.usr.user.webservicedeleteuser.handler;

import api.lifeplanner.services.usr.user.webservicedeleteuser.structures.RequestDeleteUser;
import api.lifeplanner.services.usr.user.webservicedeleteuser.structures.ResponseDeleteUser;

import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.types.OperationException;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/02/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for DELETE User (Usr) endpoint. Loads the User, deletes with {@link UserDao}, throws OperationException if not found.
 */

@Service
public class HandlerDeleteUser {

    private final UserDao userDao;

    public HandlerDeleteUser(UserDao userDao) {
        this.userDao = userDao;
    }

    public ResponseDeleteUser execute(RequestDeleteUser request) {

        User user = userDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        userDao.delete(user);
        return new ResponseDeleteUser(user);
    }
}
