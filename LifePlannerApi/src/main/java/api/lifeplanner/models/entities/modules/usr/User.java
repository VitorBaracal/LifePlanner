package api.lifeplanner.models.entities.modules.usr;

import api.lifeplanner.shared.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.enums.modules.usr.EnumUserRole;
import java.time.LocalDateTime;
import jakarta.persistence.*;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing a system user.
 */

@Entity
@Table(name = "sys_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, unique = true, length = 60)
    private String username;

    @Column(unique = true, length = 14)
    private String cpf;

    @Column(unique = true, length = 18)
    private String cnpj;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "api_key", nullable = false, unique = true, length = 255)
    private String apiKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnumUserStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnumUserRole role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnumUserPlan plan;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public User() { }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public EnumUserStatus getStatus() {
        return status;
    }

    public void setStatus(EnumUserStatus status) {
        this.status = status;
    }

    public EnumUserRole getRole() {
        return role;
    }

    public void setRole(EnumUserRole role) {
        this.role = role;
    }

    public EnumUserPlan getPlan() {
        return plan;
    }

    public void setPlan(EnumUserPlan plan) {
        this.plan = plan;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();

        if (this.status == null) this.status = EnumUserStatus.ACTIVE;
        if (this.role == null) this.role = EnumUserRole.USER;
        if (this.plan == null) this.plan = EnumUserPlan.FREE;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
