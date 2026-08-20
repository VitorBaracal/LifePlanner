package api.lifeplanner.modules.endpoints.usr.userGroup.get.items;

import api.lifeplanner.models.entities.modules.usr.GroupMember;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Description: Group member summary embedded in GET Group (Usr) responses.
 */

@JsonPropertyOrder({ "memberId", "user", "name", "username", "role", "status", "joinedAt" })
public class ResponseGetGroupMemberItem {

    private final Long memberId;
    private final Long user;
    private final String name;
    private final String username;
    private final String role;
    private final String status;
    private final LocalDateTime joinedAt;

    public ResponseGetGroupMemberItem(GroupMember member) {
        this.memberId = member.getId();
        this.user = member.getUser().getId();
        this.name = member.getUser().getName();
        this.username = member.getUser().getUsername();
        this.role = member.getRole().name();
        this.status = member.getStatus().name();
        this.joinedAt = member.getCreatedAt();
    }

    public Long getMemberId() {
        return memberId;
    }

    public Long getUser() {
        return user;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }
}
