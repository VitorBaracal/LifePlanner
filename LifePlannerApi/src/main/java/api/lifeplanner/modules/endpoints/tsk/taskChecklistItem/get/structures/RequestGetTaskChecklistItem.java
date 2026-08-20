package api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: HTTP request DTO for GET TaskChecklistItem (Tsk). Optional filters and pagination.
 */

public class RequestGetTaskChecklistItem extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by checklist item id."
    )
    private MultiValue<Long> id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by owner user id (admin only).",
        visibility = EnumFieldVisibility.ADMIN_ONLY
    )
    private MultiValue<Long> user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CHECKLIST,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by checklist id."
    )
    private MultiValue<Long> checklist;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TITLE,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "Optional filter by item title."
    )
    private MultiValue<String> title;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CHECKED,
        type = EnumTypeData.BOOLEAN,
        required = false,
        length = 0,
        description = "Optional filter by checked flag."
    )
    private MultiValue<Boolean> checked;

    public MultiValue<Long> getId() {
        return id;
    }

    public void setId(MultiValue<Long> id) {
        this.id = id;
    }

    public MultiValue<Long> getUser() {
        return user;
    }

    public void setUser(MultiValue<Long> user) {
        this.user = user;
    }

    public MultiValue<Long> getChecklist() {
        return checklist;
    }

    public void setChecklist(MultiValue<Long> checklist) {
        this.checklist = checklist;
    }

    public MultiValue<String> getTitle() {
        return title;
    }

    public void setTitle(MultiValue<String> title) {
        this.title = title;
    }

    public MultiValue<Boolean> getChecked() {
        return checked;
    }

    public void setChecked(MultiValue<Boolean> checked) {
        this.checked = checked;
    }
}
