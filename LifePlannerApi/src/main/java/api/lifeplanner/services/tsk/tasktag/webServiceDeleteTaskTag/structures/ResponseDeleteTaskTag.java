package api.lifeplanner.services.tsk.tasktag.webServiceDeleteTaskTag.structures;

import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Description: HTTP response DTO for DELETE TaskTag (Tsk). Result payload with the link state before removal.
 */

@JsonPropertyOrder({ "id", "taskId", "tagId", "tagName", "userId", "createdAt" })
public class ResponseDeleteTaskTag {

    private final Long id;
    private final Long taskId;
    private final Long tagId;
    private final String tagName;
    private final Long userId;
    private final LocalDateTime createdAt;

    public ResponseDeleteTaskTag(TaskTag taskTag) {
        this.id = taskTag.getId();
        this.taskId = taskTag.getTask().getId();
        this.tagId = taskTag.getTag().getId();
        this.tagName = taskTag.getTag().getName();
        this.userId = taskTag.getUser().getId();
        this.createdAt = taskTag.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getTaskId() {
        return taskId;
    }

    public Long getTagId() {
        return tagId;
    }

    public String getTagName() {
        return tagName;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
