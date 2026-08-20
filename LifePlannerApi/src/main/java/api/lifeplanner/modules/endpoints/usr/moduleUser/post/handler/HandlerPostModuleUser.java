package api.lifeplanner.modules.endpoints.usr.moduleUser.post.handler;

import api.lifeplanner.modules.services.usr.moduleUser.ServiceCreateModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures.RequestPostModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures.ResponsePostModuleUser;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Event handler for POST ModuleUser (Usr) endpoint. Delegates create rules to {@link ServiceCreateModuleUser}.
 */

@Service
public class HandlerPostModuleUser {

    private final ServiceCreateModuleUser serviceCreateModuleUser;

    public HandlerPostModuleUser(ServiceCreateModuleUser serviceCreateModuleUser) {
        this.serviceCreateModuleUser = serviceCreateModuleUser;
    }

    public List<ResponsePostModuleUser> execute(RequestPostModuleUser request) {
        return serviceCreateModuleUser.execute(request);
    }
}
