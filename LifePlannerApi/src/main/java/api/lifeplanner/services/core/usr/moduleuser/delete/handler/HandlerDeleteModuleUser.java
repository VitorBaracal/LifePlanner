package api.lifeplanner.services.core.usr.moduleuser.delete.handler;

import api.lifeplanner.services.business.usr.moduleuser.ServiceDeleteModuleUser;
import api.lifeplanner.services.core.usr.moduleuser.delete.structures.RequestDeleteModuleUser;
import api.lifeplanner.services.core.usr.moduleuser.delete.structures.ResponseDeleteModuleUser;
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
