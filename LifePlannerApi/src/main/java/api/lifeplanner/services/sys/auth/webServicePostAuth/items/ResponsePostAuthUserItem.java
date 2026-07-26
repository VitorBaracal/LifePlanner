package api.lifeplanner.services.sys.auth.webServicePostAuth.items;

import api.lifeplanner.models.entities.modules.usr.User;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Description: Authenticated user summary returned by POST Auth.
 */

@JsonPropertyOrder({ "id", "name", "email", "username" })
public class ResponsePostAuthUserItem {

    private final Long id;
    private final String name;
    private final String email;
    private final String username;

    public ResponsePostAuthUserItem(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.username = user.getUsername();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }
}
