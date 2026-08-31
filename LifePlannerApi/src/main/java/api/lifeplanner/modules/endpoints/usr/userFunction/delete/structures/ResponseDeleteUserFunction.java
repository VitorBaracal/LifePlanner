package api.lifeplanner.modules.endpoints.usr.userFunction.delete.structures;

import api.lifeplanner.models.entities.modules.usr.UserFunction;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.items.ResponseGetUserFunctionFunctionItem;
import api.lifeplanner.modules.endpoints.usr.userFunction.get.items.ResponseGetUserFunctionUserItem;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: HTTP response DTO for DELETE UserFunction (Usr). Result payload for the delete operation, with the link state before removal.
 */

@JsonPropertyOrder({ "id", "user", "function", "createdAt" })
public class ResponseDeleteUserFunction {

    private final Long id;
    private final ResponseGetUserFunctionUserItem user;
    private final ResponseGetUserFunctionFunctionItem function;
    private final LocalDateTime createdAt;

    public ResponseDeleteUserFunction(UserFunction userFunction) {
        this.id = userFunction.getId();
        this.user = new ResponseGetUserFunctionUserItem(userFunction.getUser());
        this.function = new ResponseGetUserFunctionFunctionItem(userFunction.getFunction());
        this.createdAt = userFunction.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public ResponseGetUserFunctionUserItem getUser() {
        return user;
    }

    public ResponseGetUserFunctionFunctionItem getFunction() {
        return function;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
