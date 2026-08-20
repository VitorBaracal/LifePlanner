package api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

import java.util.List;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: HTTP request DTO for POST ModuleUser (Usr). Extends BaseRequest; carries the payload to create User–Module links.
 */

public class RequestPostModuleUser extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the user to be related to the module"
    )
    private Long user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULES,
        type = EnumTypeData.ARRAY,
        required = true,
        length = 0,
        description = "List of module ids to be related to the user"
    )
    private List<Long> modules;

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public List<Long> getModules() {
        return modules;
    }

    public void setModules(List<Long> modules) {
        this.modules = modules;
    }
}
