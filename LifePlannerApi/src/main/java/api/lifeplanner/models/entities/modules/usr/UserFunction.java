package api.lifeplanner.models.entities.modules.usr;

import api.lifeplanner.models.entities.modules.sys.Function;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing the relationship between User and Function.
 */

@Entity
@Table(
    name = "usr_user_functions",
    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "function_id"})
)
public class UserFunction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "function_id", nullable = false)
    private Function function;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public UserFunction() { }

    public UserFunction(User user, Function function) {
        this.user = user;
        this.function = function;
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

    public Function getFunction() {
        return function;
    }

    public void setFunction(Function function) {
        this.function = function;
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
