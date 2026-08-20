package api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: HTTP request DTO for POST TaskChecklistItem (Tsk). Creates an item on an existing checklist.
 */

public class RequestPostTaskChecklistItem extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CHECKLIST,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the checklist that owns the item."
    )
    private Long checklist;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TITLE,
        type = EnumTypeData.STRING,
        required = true,
        length = 200,
        description = "Display title of the checklist item."
    )
    private String title;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.POSITION,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Optional order among items on the checklist. Defaults to append at the end."
    )
    private Integer position;

    public Long getChecklist() {
        return checklist;
    }

    public void setChecklist(Long checklist) {
        this.checklist = checklist;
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
}
