package api.lifeplanner.modules.endpoints.usr.userFunction.get.structures;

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
 * Description: HTTP response DTO for GET UserFunction (Usr). Projected field set for a single User–Function link row.
 */

@JsonPropertyOrder({ "id", "user", "function", "createdAt" })
public class ResponseGetUserFunction {

    private final Long id;
    private final ResponseGetUserFunctionUserItem user;
    private final ResponseGetUserFunctionFunctionItem function;
    private final LocalDateTime createdAt;

    public ResponseGetUserFunction(UserFunction userFunction) {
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
