package api.lifeplanner.services.core.sys.auth.post.handler;

import api.lifeplanner.services.business.sys.auth.ServiceAuthenticate;
import api.lifeplanner.services.core.sys.auth.post.structures.RequestPostAuth;
import api.lifeplanner.services.core.sys.auth.post.structures.ResponsePostAuth;
import org.springframework.stereotype.Service;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Description: Event handler for POST Auth (Sys) endpoint. Delegates credential validation and JWT issuance to {@link ServiceAuthenticate}.
 */

@Service
public class HandlerPostAuth {

    private final ServiceAuthenticate serviceAuthenticate;

    public HandlerPostAuth(ServiceAuthenticate serviceAuthenticate) {
        this.serviceAuthenticate = serviceAuthenticate;
    }

    public ResponsePostAuth execute(RequestPostAuth request) {
        return serviceAuthenticate.execute(request);
    }
}
