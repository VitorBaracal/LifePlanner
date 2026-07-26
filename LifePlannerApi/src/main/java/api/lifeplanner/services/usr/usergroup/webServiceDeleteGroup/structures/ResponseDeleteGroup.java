package api.lifeplanner.services.usr.usergroup.webServiceDeleteGroup.structures;

import api.lifeplanner.models.entities.modules.usr.Group;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP response DTO for DELETE Group (Usr). Result payload with the group state after deactivation.
 */

@JsonPropertyOrder({ "id", "name", "status", "createdAt", "updatedAt" })
public class ResponseDeleteGroup {

    private final Long id;
    private final String name;
    private final String status;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteGroup(Group group) {
        this.id = group.getId();
        this.name = group.getName();
        this.status = group.getStatus().name();
        this.createdAt = group.getCreatedAt();
        this.updatedAt = group.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
