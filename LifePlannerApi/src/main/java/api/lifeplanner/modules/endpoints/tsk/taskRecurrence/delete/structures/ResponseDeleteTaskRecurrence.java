package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.delete.structures;

import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: HTTP response DTO for DELETE TaskRecurrence (Tsk). Snapshot before unlink/delete.
 */

@JsonPropertyOrder({
    "id", "motherTask", "user", "intervalUnit", "intervalValue", "endsAt",
    "includeChildren", "horizon", "active", "createdAt", "updatedAt"
})
public class ResponseDeleteTaskRecurrence {

    private final Long id;
    private final Long motherTask;
    private final Long user;
    private final String intervalUnit;
    private final Integer intervalValue;
    private final LocalDateTime endsAt;
    private final boolean includeChildren;
    private final Integer horizon;
    private final boolean active;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteTaskRecurrence(TaskRecurrence recurrence) {
        this.id = recurrence.getId();
        this.motherTask = recurrence.getMotherTask().getId();
        this.user = recurrence.getUser().getId();
        this.intervalUnit = recurrence.getIntervalUnit().name();
        this.intervalValue = recurrence.getIntervalValue();
        this.endsAt = recurrence.getEndsAt();
        this.includeChildren = recurrence.isIncludeChildren();
        this.horizon = recurrence.getHorizon();
        this.active = recurrence.isActive();
        this.createdAt = recurrence.getCreatedAt();
        this.updatedAt = recurrence.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getMotherTask() {
        return motherTask;
    }

    public Long getUser() {
        return user;
    }

    public String getIntervalUnit() {
        return intervalUnit;
    }

    public Integer getIntervalValue() {
        return intervalValue;
    }

    public LocalDateTime getEndsAt() {
        return endsAt;
    }

    public boolean isIncludeChildren() {
        return includeChildren;
    }

    public Integer getHorizon() {
        return horizon;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}