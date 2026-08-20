package api.lifeplanner.modules.endpoints.sys.tag.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: HTTP request DTO for POST Tag (Sys). Extends BaseRequest; carries the payload to create a Tag.
 */

public class RequestPostTag extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional owner user id when creating for another account (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private Long user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULE,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional module id for the tag; omit for a global tag."
    )
    private Long module;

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

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getModule() {
        return module;
    }

    public void setModule(Long module) {
        this.module = module;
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
