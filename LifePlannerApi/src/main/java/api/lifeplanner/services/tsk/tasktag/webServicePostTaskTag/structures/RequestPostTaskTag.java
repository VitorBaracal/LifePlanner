package api.lifeplanner.services.tsk.tasktag.webServicePostTaskTag.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: HTTP request DTO for POST TaskTag (Tsk). Links an existing tag to a task.
 */

public class RequestPostTaskTag extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TASK_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the task to receive the tag."
    )
    private Long taskId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.TAG_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the tag to link to the task."
    )
    private Long tagId;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }
}
