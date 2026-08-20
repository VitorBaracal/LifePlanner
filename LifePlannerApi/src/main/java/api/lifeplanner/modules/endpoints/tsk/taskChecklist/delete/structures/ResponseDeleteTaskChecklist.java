package api.lifeplanner.modules.endpoints.tsk.taskChecklist.delete.structures;

import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: HTTP response DTO for DELETE TaskChecklist (Tsk). Snapshot before delete.
 */

@JsonPropertyOrder({
    "id", "task", "user", "name", "position", "createdAt", "updatedAt"
})
public class ResponseDeleteTaskChecklist {

    private final Long id;
    private final Long task;
    private final Long user;
    private final String name;
    private final Integer position;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteTaskChecklist(TaskChecklist checklist) {
        this.id = checklist.getId();
        this.task = checklist.getTask().getId();
        this.user = checklist.getUser().getId();
        this.name = checklist.getName();
        this.position = checklist.getPosition();
        this.createdAt = checklist.getCreatedAt();
        this.updatedAt = checklist.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getTask() {
        return task;
    }

    public Long getUser() {
        return user;
    }

    public String getName() {
        return name;
    }

    public Integer getPosition() {
        return position;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
