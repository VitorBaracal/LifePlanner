package api.lifeplanner.services.core.usr.user.put.handler;

import api.lifeplanner.services.business.usr.user.ServiceUpdateUser;
import api.lifeplanner.services.core.usr.user.put.structures.RequestPutUser;
import api.lifeplanner.services.core.usr.user.put.structures.ResponsePutUser;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for PUT User (Usr) endpoint. Delegates update rules to {@link ServiceUpdateUser}.
 */

@Service
public class HandlerPutUser {

    private final ServiceUpdateUser serviceUpdateUser;

    public HandlerPutUser(ServiceUpdateUser serviceUpdateUser) {
        this.serviceUpdateUser = serviceUpdateUser;
    }

    public ResponsePutUser execute(RequestPutUser request) {
        return serviceUpdateUser.execute(request);
    }
}
