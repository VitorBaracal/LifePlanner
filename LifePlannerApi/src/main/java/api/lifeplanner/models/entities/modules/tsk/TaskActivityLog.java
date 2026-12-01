package api.lifeplanner.models.entities.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskActivityAction;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Description: Append-only activity row for a task timeline in {@code tsk_task_activity_logs}.
 * {@code user} is the actor who performed the action (not necessarily the task owner).
 * Rows are removed with the task on delete (timeline only exists while the task screen exists).
 */

@Entity
@Table(
    name = "tsk_task_activity_logs",
    indexes = {
        @Index(name = "idx_tsk_task_activity_logs_task_created", columnList = "task_id, created_at"),
        @Index(name = "idx_tsk_task_activity_logs_user", columnList = "user_id")
    }
)
public class TaskActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "task_id", nullable = false)
    private Long taskId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private EnumTaskActivityAction action;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private EnumEntity entity;

    @Column(name = "object_id")
    private Long objectId;

    @Column(nullable = false, columnDefinition = "text")
    private String changes;

    @Column(columnDefinition = "text")
    private String context;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public TaskActivityLog() { }

    public Long getId() {
        return id;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public EnumTaskActivityAction getAction() {
        return action;
    }

    public void setAction(EnumTaskActivityAction action) {
        this.action = action;
    }

    public EnumEntity getEntity() {
        return entity;
    }

    public void setEntity(EnumEntity entity) {
        this.entity = entity;
    }

    public Long getObjectId() {
        return objectId;
    }

    public void setObjectId(Long objectId) {
        this.objectId = objectId;
    }

    public String getChanges() {
        return changes;
    }

    public void setChanges(String changes) {
        this.changes = changes;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
