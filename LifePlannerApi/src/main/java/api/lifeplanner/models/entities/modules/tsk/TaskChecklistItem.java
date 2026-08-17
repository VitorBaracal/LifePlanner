package api.lifeplanner.models.entities.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing an item belonging to a {@link TaskChecklist} in tsk_task_checklist_items.
 */

@Entity
@Table(name = "tsk_task_checklist_items")
public class TaskChecklistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checklist_id", nullable = false)
    private TaskChecklist checklist;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false)
    private boolean checked;

    @Column(nullable = false)
    private Integer position;

    @Column(name = "checked_at")
    private LocalDateTime checkedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public TaskChecklistItem() { }

    public TaskChecklistItem(TaskChecklist checklist, User user, String title, Integer position) {
        this.checklist = checklist;
        this.user = user;
        this.title = title;
        this.position = position;
        this.checked = false;
    }

    public Long getId() {
        return id;
    }

    public TaskChecklist getChecklist() {
        return checklist;
    }

    public void setChecklist(TaskChecklist checklist) {
        this.checklist = checklist;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public void setCheckedAt(LocalDateTime checkedAt) {
        this.checkedAt = checkedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.position == null) {
            this.position = 0;
        }
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
