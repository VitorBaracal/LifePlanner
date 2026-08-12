package api.lifeplanner.models.entities.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskDependencyType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing a directed link between two {@link Task} rows in tsk_task_dependencies ({@code origin} → {@code target}).
 */

@Entity
@Table(
    name = "tsk_task_dependencies",
    uniqueConstraints = @UniqueConstraint(columnNames = {"origin_task_id", "target_task_id", "type"})
)
public class TaskDependency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "origin_task_id", nullable = false)
    private Task originTask;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_task_id", nullable = false)
    private Task targetTask;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnumTaskDependencyType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public TaskDependency() { }

    public TaskDependency(Task originTask, Task targetTask, EnumTaskDependencyType type, User user) {
        this.originTask = originTask;
        this.targetTask = targetTask;
        this.type = type;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public Task getOriginTask() {
        return originTask;
    }

    public void setOriginTask(Task originTask) {
        this.originTask = originTask;
    }

    public Task getTargetTask() {
        return targetTask;
    }

    public void setTargetTask(Task targetTask) {
        this.targetTask = targetTask;
    }

    public EnumTaskDependencyType getType() {
        return type;
    }

    public void setType(EnumTaskDependencyType type) {
        this.type = type;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
