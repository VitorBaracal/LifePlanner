package api.lifeplanner.modules.endpoints.tsk.taskTag.delete.structures;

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

@JsonPropertyOrder({ "id", "task", "tag", "tagName", "user", "createdAt" })
public class ResponseDeleteTaskTag {

    private final Long id;
    private final Long task;
    private final Long tag;
    private final String tagName;
    private final Long user;
    private final LocalDateTime createdAt;

    public ResponseDeleteTaskTag(TaskTag taskTag) {
        this.id = taskTag.getId();
        this.task = taskTag.getTask().getId();
        this.tag = taskTag.getTag().getId();
        this.tagName = taskTag.getTag().getName();
        this.user = taskTag.getUser().getId();
        this.createdAt = taskTag.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getTask() {
        return task;
    }

    public Long getTag() {
        return tag;
    }

    public String getTagName() {
        return tagName;
    }

    public Long getUser() {
        return user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
