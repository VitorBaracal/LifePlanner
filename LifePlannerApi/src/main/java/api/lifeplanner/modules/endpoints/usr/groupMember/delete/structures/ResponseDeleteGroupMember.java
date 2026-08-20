package api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures;

import api.lifeplanner.models.entities.modules.usr.GroupMember;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP response DTO for DELETE GroupMember (Usr). Returns the details of the removed membership record.
 */

@JsonPropertyOrder({ "id", "group", "user", "role", "status", "createdAt" })
public class ResponseDeleteGroupMember {

    private final Long id;
    private final Long group;
    private final Long user;
    private final String role;
    private final String status;
    private final LocalDateTime createdAt;

    public ResponseDeleteGroupMember(GroupMember member) {
        this.id = member.getId();
        this.group = member.getGroup().getId();
        this.user = member.getUser().getId();
        this.role = member.getRole().name();
        this.status = member.getStatus().name();
        this.createdAt = member.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getGroup() {
        return group;
    }

    public Long getUser() {
        return user;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
