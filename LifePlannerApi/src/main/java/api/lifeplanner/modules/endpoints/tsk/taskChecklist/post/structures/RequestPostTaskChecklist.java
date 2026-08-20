package api.lifeplanner.modules.endpoints.tsk.taskChecklist.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: HTTP request DTO for POST TaskChecklist (Tsk). Creates a named checklist on an existing task.
 */

public class RequestPostTaskChecklist extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TASK,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the task that owns the checklist."
    )
    private Long task;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = true,
        length = 200,
        description = "Display name of the checklist."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.POSITION,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 10,
        description = "Optional order among checklists on the task. Defaults to append at the end."
    )
    private Integer position;

    public Long getTask() {
        return task;
    }

    public void setTask(Long task) {
        this.task = task;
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
