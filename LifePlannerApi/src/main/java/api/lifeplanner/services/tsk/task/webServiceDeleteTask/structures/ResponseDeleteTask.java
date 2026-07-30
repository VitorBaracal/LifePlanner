package api.lifeplanner.services.tsk.task.webServiceDeleteTask.structures;

import api.lifeplanner.models.entities.modules.tsk.Task;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: HTTP response DTO for DELETE Task (Tsk). Result payload for the Task delete operation, with the row state before removal.
 */

@JsonPropertyOrder({ "id", "userId", "groupId", "sprintId", "title", "description", "status", "priority", "startDate", "dueDate", "completedAt", "createdAt", "updatedAt" })
public class ResponseDeleteTask {

    private final Long id;
    private final Long userId;
    private final Long groupId;
    private final Long sprintId;
    private final String title;
    private final String description;
    private final String status;
    private final String priority;
    private final LocalDateTime startDate;
    private final LocalDateTime dueDate;
    private final LocalDateTime completedAt;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteTask(Task task) {
        this.id = task.getId();
        this.userId = task.getUser().getId();
        this.groupId = task.getGroup() != null ? task.getGroup().getId() : null;
        this.sprintId = task.getSprint().getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.status = task.getStatus().name();
        this.priority = task.getPriority().name();
        this.startDate = task.getStartDate();
        this.dueDate = task.getDueDate();
        this.completedAt = task.getCompletedAt();
        this.createdAt = task.getCreatedAt();
        this.updatedAt = task.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public Long getSprintId() {
        return sprintId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
