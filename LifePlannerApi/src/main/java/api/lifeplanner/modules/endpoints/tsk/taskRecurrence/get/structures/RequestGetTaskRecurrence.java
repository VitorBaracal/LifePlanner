package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumFieldVisibility;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskRecurrenceInterval;
import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: HTTP request DTO for GET TaskRecurrence (Tsk). Optional filters and pagination.
 */

public class RequestGetTaskRecurrence extends BaseFilters {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by recurrence id."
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
        fieldName = EnumTypeField.MOTHER_TASK,
        type = EnumTypeData.LONG,
        required = false,
        length = 20,
        description = "Optional filter by mother task id."
    )
    private MultiValue<Long> motherTask;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ACTIVE,
        type = EnumTypeData.BOOLEAN,
        required = false,
        length = 0,
        description = "Optional filter by active flag."
    )
    private MultiValue<Boolean> active;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.INTERVAL_UNIT,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumTaskRecurrenceInterval.class,
        length = 0,
        description = "Optional filter by interval unit."
    )
    private MultiValue<String> intervalUnit;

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

    public MultiValue<Long> getMotherTask() {
        return motherTask;
    }

    public void setMotherTask(MultiValue<Long> motherTask) {
        this.motherTask = motherTask;
    }

    public MultiValue<Boolean> getActive() {
        return active;
    }

    public void setActive(MultiValue<Boolean> active) {
        this.active = active;
    }

    public MultiValue<String> getIntervalUnit() {
        return intervalUnit;
    }

    public void setIntervalUnit(MultiValue<String> intervalUnit) {
        this.intervalUnit = intervalUnit;
    }
}