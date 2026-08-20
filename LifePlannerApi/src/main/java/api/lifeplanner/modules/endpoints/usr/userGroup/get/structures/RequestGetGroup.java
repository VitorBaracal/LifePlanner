package api.lifeplanner.modules.endpoints.usr.userGroup.get.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for GET UserGroup (Usr). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing UserGroup records. Non-admin callers are automatically scoped to their own group.
 */

public class RequestGetGroup extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by group id (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "Optional filter by group name (partial match, case-insensitive; admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<String> name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumUserStatus.class,
        length = 0,
        description = "Optional filter by group status (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<String> status;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<String> getName() {
        return name;
    }

    public void setName(MultiValue<String> name) {
        this.name = name;
    }

    public MultiValue<String> getStatus() {
        return status;
    }

    public void setStatus(MultiValue<String> status) {
        this.status = status;
    }
}
