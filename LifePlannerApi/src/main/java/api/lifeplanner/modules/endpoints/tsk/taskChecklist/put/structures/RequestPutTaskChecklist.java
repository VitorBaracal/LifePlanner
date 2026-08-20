package api.lifeplanner.modules.endpoints.tsk.taskChecklist.put.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: HTTP request DTO for PUT TaskChecklist (Tsk). Updates mutable checklist fields.
 */

public class RequestPutTaskChecklist extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Checklist id to update."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "Optional checklist name update."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.POSITION,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Optional order among checklists on the task."
    )
    private Integer position;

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

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}
