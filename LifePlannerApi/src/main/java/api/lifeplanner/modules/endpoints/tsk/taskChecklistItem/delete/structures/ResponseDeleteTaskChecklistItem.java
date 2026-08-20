package api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.delete.structures;

import api.lifeplanner.models.entities.modules.tsk.TaskChecklistItem;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: HTTP response DTO for DELETE TaskChecklistItem (Tsk). Snapshot before delete.
 */

@JsonPropertyOrder({
    "id", "checklist", "user", "title", "checked", "position", "checkedAt", "createdAt", "updatedAt"
})
public class ResponseDeleteTaskChecklistItem {

    private final Long id;
    private final Long checklist;
    private final Long user;
    private final String title;
    private final boolean checked;
    private final Integer position;
    private final LocalDateTime checkedAt;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteTaskChecklistItem(TaskChecklistItem item) {
        this.id = item.getId();
        this.checklist = item.getChecklist().getId();
        this.user = item.getUser().getId();
        this.title = item.getTitle();
        this.checked = item.isChecked();
        this.position = item.getPosition();
        this.checkedAt = item.getCheckedAt();
        this.createdAt = item.getCreatedAt();
        this.updatedAt = item.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getChecklist() {
        return checklist;
    }

    public Long getUser() {
        return user;
    }

    public String getTitle() {
        return title;
    }

    public boolean isChecked() {
        return checked;
    }

    public Integer getPosition() {
        return position;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
