package api.lifeplanner.services.usr.moduleuser.webServiceGetModuleUser.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.filters.BaseFilters;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: HTTP request DTO for GET ModuleUser (Usr). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing ModuleUser records.
 */

public class RequestGetModuleUser extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by module-user relationship id."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by user id."
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULE_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by module id."
    )
    private Long moduleId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }
}
