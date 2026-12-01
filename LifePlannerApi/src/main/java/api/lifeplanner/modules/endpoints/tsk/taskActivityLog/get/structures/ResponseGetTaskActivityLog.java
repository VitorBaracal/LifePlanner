package api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.structures;

import api.lifeplanner.models.entities.modules.tsk.TaskActivityLog;
import api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.items.ResponseGetTaskActivityLogUserItem;
import api.lifeplanner.shared.utils.modules.FieldChange;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Description: HTTP response DTO for GET TaskActivityLog (Tsk).
 */

@JsonPropertyOrder({
    "id", "task", "user", "action", "entity", "objectId", "changes", "context", "createdAt"
})
public class ResponseGetTaskActivityLog {

    private final Long id;
    private final Long task;
    private final ResponseGetTaskActivityLogUserItem user;
    private final String action;
    private final String entity;
    private final Long objectId;
    private final List<FieldChange> changes;
    private final Map<String, Object> context;
    private final LocalDateTime createdAt;

    public ResponseGetTaskActivityLog(
        TaskActivityLog log,
        List<FieldChange> changes,
        Map<String, Object> context
    ) {
        this.id = log.getId();
        this.task = log.getTaskId();
        this.user = log.getUser() != null ? new ResponseGetTaskActivityLogUserItem(log.getUser()) : null;
        this.action = log.getAction() != null ? log.getAction().name() : null;
        this.entity = log.getEntity() != null ? log.getEntity().name() : null;
        this.objectId = log.getObjectId();
        this.changes = changes == null ? List.of() : changes;
        this.context = context;
        this.createdAt = log.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getTask() {
        return task;
    }

    public ResponseGetTaskActivityLogUserItem getUser() {
        return user;
    }

    public String getAction() {
        return action;
    }

    public String getEntity() {
        return entity;
    }

    public Long getObjectId() {
        return objectId;
    }

    public List<FieldChange> getChanges() {
        return changes;
    }

    public Map<String, Object> getContext() {
        return context;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
