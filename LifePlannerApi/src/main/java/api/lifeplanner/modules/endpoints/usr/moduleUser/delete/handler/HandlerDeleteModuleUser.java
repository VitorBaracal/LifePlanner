package api.lifeplanner.modules.endpoints.usr.moduleUser.delete.handler;

import api.lifeplanner.modules.services.usr.moduleUser.ServiceDeleteModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.structures.RequestDeleteModuleUser;
import api.lifeplanner.modules.endpoints.usr.moduleUser.delete.structures.ResponseDeleteModuleUser;
import org.springframework.stereotype.Service;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: Event handler for DELETE ModuleUser (Usr) endpoint. Delegates delete rules to {@link ServiceDeleteModuleUser}.
 */

@Service
public class HandlerDeleteModuleUser {

    private final ServiceDeleteModuleUser serviceDeleteModuleUser;

    public HandlerDeleteModuleUser(ServiceDeleteModuleUser serviceDeleteModuleUser) {
        this.serviceDeleteModuleUser = serviceDeleteModuleUser;
    }

    public ResponseDeleteModuleUser execute(RequestDeleteModuleUser request) {
        return serviceDeleteModuleUser.execute(request);
    }
}
