package api.lifeplanner.modules.endpoints.usr.userFunction.get.items;

import api.lifeplanner.models.entities.modules.sys.Function;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Description: Function summary embedded in GET UserFunction (Usr) responses.
 */

@JsonPropertyOrder({ "id", "code", "module" })
public class ResponseGetUserFunctionFunctionItem {

    private final Long id;
    private final String code;
    private final EnumModules module;

    public ResponseGetUserFunctionFunctionItem(Function function) {
        this.id = function.getId();
        this.code = function.getCode();
        this.module = function.getModule();
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public EnumModules getModule() {
        return module;
    }
}
