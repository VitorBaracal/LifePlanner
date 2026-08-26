package api.lifeplanner.modules.endpoints.usr.userFunction.get.items;

import api.lifeplanner.models.entities.modules.usr.User;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: User summary embedded in GET UserFunction (Usr) responses.
 */

@JsonPropertyOrder({ "id", "name" })
public class ResponseGetUserFunctionUserItem {

    private final Long id;
    private final String name;

    public ResponseGetUserFunctionUserItem(User user) {
        this.id = user.getId();
        this.name = user.getName();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
