package api.lifeplanner.modules.endpoints.tsk.taskTag.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: HTTP request DTO for POST TaskTag (Tsk). Links an existing tag to a task.
 */

public class RequestPostTaskTag extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TASK,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the task to receive the tag."
    )
    private Long task;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TAG,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the tag to link to the task."
    )
    private Long tag;

    public Long getTask() {
        return task;
    }

    public void setTask(Long task) {
        this.task = task;
    }

    public Long getTag() {
        return tag;
    }

    public void setTag(Long tag) {
        this.tag = tag;
    }
}
