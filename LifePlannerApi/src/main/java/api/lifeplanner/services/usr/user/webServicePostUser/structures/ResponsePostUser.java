package api.lifeplanner.services.usr.user.webServicePostUser.structures;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import api.lifeplanner.models.entities.modules.usr.User;
import java.time.LocalDateTime;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: HTTP response DTO for POST User (Usr). Result payload for the User create operation.
 */

@JsonPropertyOrder({ "id", "name", "username", "cpf", "cnpj", "email", "apiKey", "status", "role", "plan", "createdAt", "updatedAt"})
public class ResponsePostUser {

    private final Long id;
    private final String name;
    private final String username;
    private final String cpf;
    private final String cnpj;
    private final String email;
    private final String apiKey;
    private final String status;
    private final String role;
    private final String plan;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponsePostUser(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.username = user.getUsername();
        this.cpf = user.getCpf();
        this.cnpj = user.getCnpj();
        this.email = user.getEmail();
        this.apiKey = user.getApiKey();
        this.status = user.getStatus().toString();
        this.role = user.getRole().toString();
        this.plan = user.getPlan().toString();
        this.createdAt = user.getCreatedAt();
        this.updatedAt = user.getUpdatedAt();
    }

    /**
     * Getters
     */

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getEmail() {
        return email;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getStatus() {
        return status;
    }

    public String getRole() {
        return role;
    }

    public String getPlan() {
        return plan;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
