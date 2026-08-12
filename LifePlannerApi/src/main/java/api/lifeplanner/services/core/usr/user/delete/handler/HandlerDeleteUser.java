package api.lifeplanner.services.core.usr.user.delete.handler;

import api.lifeplanner.services.business.usr.user.ServiceDeleteUser;
import api.lifeplanner.services.core.usr.user.delete.structures.RequestDeleteUser;
import api.lifeplanner.services.core.usr.user.delete.structures.ResponseDeleteUser;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for DELETE User (Usr) endpoint. Delegates delete rules to {@link ServiceDeleteUser}.
 */

@Service
public class HandlerDeleteUser {

    private final ServiceDeleteUser serviceDeleteUser;

    public HandlerDeleteUser(ServiceDeleteUser serviceDeleteUser) {
        this.serviceDeleteUser = serviceDeleteUser;
    }

    public ResponseDeleteUser execute(RequestDeleteUser request) {
        return serviceDeleteUser.execute(request);
    }
}
