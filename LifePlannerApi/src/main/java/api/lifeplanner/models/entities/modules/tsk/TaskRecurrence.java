package api.lifeplanner.models.entities.modules.tsk;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskRecurrenceInterval;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing a recurrence series anchored on a mother {@link Task} in tsk_task_recurrences.
 */

@Entity
@Table(name = "tsk_task_recurrences")
public class TaskRecurrence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mother_task_id", nullable = false, unique = true)
    private Task motherTask;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "interval_unit", nullable = false, length = 20)
    private EnumTaskRecurrenceInterval intervalUnit;

    @Column(name = "interval_value", nullable = false)
    private Integer intervalValue;

    @Column(name = "ends_at")
    private LocalDateTime endsAt;

    @Column(name = "include_children", nullable = false)
    private boolean includeChildren;

    @Column(nullable = false)
    private Integer horizon;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public TaskRecurrence() { }

    public TaskRecurrence(
        Task motherTask,
        User user,
        EnumTaskRecurrenceInterval intervalUnit,
        Integer intervalValue,
        LocalDateTime endsAt,
        boolean includeChildren,
        Integer horizon
    ) {
        this.motherTask = motherTask;
        this.user = user;
        this.intervalUnit = intervalUnit;
        this.intervalValue = intervalValue;
        this.endsAt = endsAt;
        this.includeChildren = includeChildren;
        this.horizon = horizon;
        this.active = true;
    }

    public Long getId() {
        return id;
    }

    public Task getMotherTask() {
        return motherTask;
    }

    public void setMotherTask(Task motherTask) {
        this.motherTask = motherTask;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public EnumTaskRecurrenceInterval getIntervalUnit() {
        return intervalUnit;
    }

    public void setIntervalUnit(EnumTaskRecurrenceInterval intervalUnit) {
        this.intervalUnit = intervalUnit;
    }

    public Integer getIntervalValue() {
        return intervalValue;
    }

    public void setIntervalValue(Integer intervalValue) {
        this.intervalValue = intervalValue;
    }

    public LocalDateTime getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(LocalDateTime endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isIncludeChildren() {
        return includeChildren;
    }

    public void setIncludeChildren(boolean includeChildren) {
        this.includeChildren = includeChildren;
    }

    public Integer getHorizon() {
        return horizon;
    }

    public void setHorizon(Integer horizon) {
        this.horizon = horizon;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.intervalValue == null) {
            this.intervalValue = 1;
        }
        if (this.horizon == null) {
            this.horizon = 2;
        }
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}