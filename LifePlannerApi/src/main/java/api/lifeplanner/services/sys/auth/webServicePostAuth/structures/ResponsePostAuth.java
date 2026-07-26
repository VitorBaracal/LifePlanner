package api.lifeplanner.services.sys.auth.webServicePostAuth.structures;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.sys.auth.webServicePostAuth.items.ResponsePostAuthAuthenticationItem;
import api.lifeplanner.services.sys.auth.webServicePostAuth.items.ResponsePostAuthUserItem;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Description: HTTP response DTO for POST Auth (Sys). Carries JWT authentication and user summary.
 */

@JsonPropertyOrder({ "authentication", "user" })
public class ResponsePostAuth {

    private final ResponsePostAuthAuthenticationItem authentication;
    private final ResponsePostAuthUserItem user;

    public ResponsePostAuth(String token, LocalDateTime expiresAt, User user) {
        this.authentication = new ResponsePostAuthAuthenticationItem(token, expiresAt);
        this.user = new ResponsePostAuthUserItem(user);
    }

    public ResponsePostAuthAuthenticationItem getAuthentication() {
        return authentication;
    }

    public ResponsePostAuthUserItem getUser() {
        return user;
    }
}
