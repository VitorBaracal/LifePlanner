package api.lifeplanner.models.entities.modules.tsk;

import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.usr.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing the many-to-many link between {@link Task} and {@link Tag} in tsk_task_tags.
 */

@Entity
@Table(
    name = "tsk_task_tags",
    uniqueConstraints = @UniqueConstraint(columnNames = {"task_id", "tag_id"})
)
public class TaskTag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tag_id", nullable = false)
    private Tag tag;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public TaskTag() { }

    public TaskTag(Task task, Tag tag, User user) {
        this.task = task;
        this.tag = tag;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public Tag getTag() {
        return tag;
    }

    public void setTag(Tag tag) {
        this.tag = tag;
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
