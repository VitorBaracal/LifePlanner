package api.lifeplanner.models.entities.modules.usr;

import api.lifeplanner.models.entities.modules.sys.Module;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 17/04/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing the relationship between User and Module.
 */

@Entity
@Table(
    name = "usr_module_users",
    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "module_id"})
)
public class ModuleUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public ModuleUser() { }

    public ModuleUser(User user, Module module) {
        this.user = user;
        this.module = module;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Module getModule() {
        return module;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
