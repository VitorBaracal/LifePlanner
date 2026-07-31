package api.lifeplanner.services.tsk.taskdependency.webServiceDeleteTaskDependency.structures;

import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: HTTP response DTO for DELETE TaskDependency (Tsk).
 */

@JsonPropertyOrder({ "id", "originTaskId", "targetTaskId", "type", "userId", "createdAt" })
public class ResponseDeleteTaskDependency {

    private final Long id;
    private final Long originTaskId;
    private final Long targetTaskId;
    private final String type;
    private final Long userId;
    private final LocalDateTime createdAt;

    public ResponseDeleteTaskDependency(TaskDependency taskDependency) {
        this.id = taskDependency.getId();
        this.originTaskId = taskDependency.getOriginTask().getId();
        this.targetTaskId = taskDependency.getTargetTask().getId();
        this.type = taskDependency.getType().name();
        this.userId = taskDependency.getUser().getId();
        this.createdAt = taskDependency.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getOriginTaskId() {
        return originTaskId;
    }

    public Long getTargetTaskId() {
        return targetTaskId;
    }

    public String getType() {
        return type;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
