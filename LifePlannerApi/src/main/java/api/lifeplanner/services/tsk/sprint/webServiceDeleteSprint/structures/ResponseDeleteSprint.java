package api.lifeplanner.services.tsk.sprint.webServiceDeleteSprint.structures;

import api.lifeplanner.models.entities.modules.tsk.Sprint;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP response DTO for DELETE Sprint (Tsk). Result payload for the delete operation, with the row state before removal.
 */

@JsonPropertyOrder({ "id", "userId", "groupId", "name", "description", "status", "priority", "startDate", "dueDate", "completedAt", "createdAt", "updatedAt" })
public class ResponseDeleteSprint {

    private final Long id;
    private final Long userId;
    private final Long groupId;
    private final String name;
    private final String description;
    private final String status;
    private final String priority;
    private final LocalDateTime startDate;
    private final LocalDateTime dueDate;
    private final LocalDateTime completedAt;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteSprint(Sprint sprint) {
        this.id = sprint.getId();
        this.userId = sprint.getUser().getId();
        this.groupId = sprint.getGroup() != null ? sprint.getGroup().getId() : null;
        this.name = sprint.getName();
        this.description = sprint.getDescription();
        this.status = sprint.getStatus().name();
        this.priority = sprint.getPriority().name();
        this.startDate = sprint.getStartDate();
        this.dueDate = sprint.getDueDate();
        this.completedAt = sprint.getCompletedAt();
        this.createdAt = sprint.getCreatedAt();
        this.updatedAt = sprint.getUpdatedAt();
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

    public String getName() {
        return name;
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
