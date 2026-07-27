package api.lifeplanner.services.sys.tag.webServicePostTag.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: HTTP request DTO for POST Tag (Sys). Extends BaseRequest; carries the payload to create a Tag.
 */

public class RequestPostTag extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional owner user id when creating for another account (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULE_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional module id for the tag; omit for a global tag."
    )
    private Long moduleId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = true,
        length = 50,
        description = "Display name of the tag."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.COLOR,
        type = EnumTypeData.STRING,
        required = true,
        length = 7,
        description = "Hex color for the tag (e.g. #RRGGBB)."
    )
    private String color;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
