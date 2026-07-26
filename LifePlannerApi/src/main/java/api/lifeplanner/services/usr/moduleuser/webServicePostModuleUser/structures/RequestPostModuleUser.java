package api.lifeplanner.services.usr.moduleuser.webServicePostModuleUser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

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
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the user to be related to the module"
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULES_ID,
        type = EnumTypeData.ARRAY,
        required = true,
        length = 0,
        description = "List of module ids to be related to the user"
    )
    private List<Long> modulesId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<Long> getModulesId() {
        return modulesId;
    }

    public void setModulesId(List<Long> modulesId) {
        this.modulesId = modulesId;
    }
}
