package api.lifeplanner.services.sys.tag.webServicePutTag.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: HTTP request DTO for PUT Tag (Sys). Extends BaseRequest; carries the payload to update a Tag.
 */

public class RequestPutTag extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Unique identifier of the tag to be updated."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 50,
        description = "Optional field to update the tag's name."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.COLOR,
        type = EnumTypeData.STRING,
        required = false,
        length = 7,
        description = "Optional field to update the tag's color."
    )
    private String color;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.MODULE_ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional field to update the tag's module id."
    )
    private Long moduleId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }
}
