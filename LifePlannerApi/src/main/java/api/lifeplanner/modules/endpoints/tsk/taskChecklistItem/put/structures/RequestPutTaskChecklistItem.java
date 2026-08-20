package api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.put.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: HTTP request DTO for PUT TaskChecklistItem (Tsk). Updates mutable item fields.
 */

public class RequestPutTaskChecklistItem extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Checklist item id to update."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TITLE,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "Optional item title update."
    )
    private String title;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.POSITION,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Optional order among items on the checklist."
    )
    private Integer position;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CHECKED,
        type = EnumTypeData.BOOLEAN,
        required = false,
        length = 0,
        description = "Optional checked flag. Sets or clears checkedAt."
    )
    private Boolean checked;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public Boolean getChecked() {
        return checked;
    }

    public void setChecked(Boolean checked) {
        this.checked = checked;
    }
}
