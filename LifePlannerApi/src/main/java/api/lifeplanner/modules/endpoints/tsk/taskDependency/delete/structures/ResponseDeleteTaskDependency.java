package api.lifeplanner.modules.endpoints.tsk.taskDependency.delete.structures;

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

@JsonPropertyOrder({ "id", "originTask", "targetTask", "type", "user", "createdAt" })
public class ResponseDeleteTaskDependency {

    private final Long id;
    private final Long originTask;
    private final Long targetTask;
    private final String type;
    private final Long user;
    private final LocalDateTime createdAt;

    public ResponseDeleteTaskDependency(TaskDependency taskDependency) {
        this.id = taskDependency.getId();
        this.originTask = taskDependency.getOriginTask().getId();
        this.targetTask = taskDependency.getTargetTask().getId();
        this.type = taskDependency.getType().name();
        this.user = taskDependency.getUser().getId();
        this.createdAt = taskDependency.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getOriginTask() {
        return originTask;
    }

    public Long getTargetTask() {
        return targetTask;
    }

    public String getType() {
        return type;
    }

    public Long getUser() {
        return user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
