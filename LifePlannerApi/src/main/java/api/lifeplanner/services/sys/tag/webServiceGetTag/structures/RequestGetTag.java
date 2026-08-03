package api.lifeplanner.services.sys.tag.webServiceGetTag.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.filters.BaseFilters;
import api.lifeplanner.models.structures.filters.MultiValue;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: HTTP request DTO for GET Tag (Sys). Extends {@link BaseFilters}; carries optional filter fields and pagination for listing Tag records.
 */

public class RequestGetTag extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by tag id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by owner user id (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULE_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by module id."
    )
    private MultiValue<Long> moduleId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 50,
        description = "Optional filter by tag name (partial match, case-insensitive)."
    )
    private MultiValue<String> name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.COLOR,
        type = EnumTypeData.STRING,
        required = false,
        length = 7,
        description = "Optional filter by exact color value (e.g. hex #RRGGBB)."
    )
    private MultiValue<String> color;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<Long> getUserId() {
        return userId;
    }

    public void setUserId(MultiValue<Long> userId) {
        this.userId = userId;
    }

    public MultiValue<Long> getModuleId() {
        return moduleId;
    }

    public void setModuleId(MultiValue<Long> moduleId) {
        this.moduleId = moduleId;
    }

    public MultiValue<String> getName() {
        return name;
    }

    public void setName(MultiValue<String> name) {
        this.name = name;
    }

    public MultiValue<String> getColor() {
        return color;
    }

    public void setColor(MultiValue<String> color) {
        this.color = color;
    }
}
