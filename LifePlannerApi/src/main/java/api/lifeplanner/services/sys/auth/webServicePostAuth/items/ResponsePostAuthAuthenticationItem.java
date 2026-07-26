package api.lifeplanner.services.sys.auth.webServicePostAuth.items;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Description: JWT authentication payload returned by POST Auth.
 */

@JsonPropertyOrder({ "token", "expiresAt" })
public class ResponsePostAuthAuthenticationItem {

    private final String token;
    private final LocalDateTime expiresAt;

    public ResponsePostAuthAuthenticationItem(String token, LocalDateTime expiresAt) {
        this.token = token;
        this.expiresAt = expiresAt;
    }

    public String getToken() {
        return token;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
}
