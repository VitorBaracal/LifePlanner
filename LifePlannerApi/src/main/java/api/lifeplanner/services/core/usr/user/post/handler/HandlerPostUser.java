package api.lifeplanner.services.core.usr.user.post.handler;

import api.lifeplanner.services.business.usr.user.ServiceCreateUser;
import api.lifeplanner.services.core.usr.user.post.structures.RequestPostUser;
import api.lifeplanner.services.core.usr.user.post.structures.ResponsePostUser;
import org.springframework.stereotype.Service;

/**
 * Created at: 09/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for POST User (Usr) endpoint. Delegates create rules to {@link ServiceCreateUser}.
 */

@Service
public class HandlerPostUser {

    private final ServiceCreateUser serviceCreateUser;

    public HandlerPostUser(ServiceCreateUser serviceCreateUser) {
        this.serviceCreateUser = serviceCreateUser;
    }

    public ResponsePostUser execute(RequestPostUser request) {
        return serviceCreateUser.execute(request);
    }
}
