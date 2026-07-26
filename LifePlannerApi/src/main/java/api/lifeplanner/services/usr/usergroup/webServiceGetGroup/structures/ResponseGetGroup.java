package api.lifeplanner.services.usr.usergroup.webServiceGetGroup.structures;

import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.services.usr.usergroup.webServiceGetGroup.items.ResponseGetGroupMemberItem;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP response DTO for GET Group (Usr). Projected field set for a single Group row, with linked members.
 */

@JsonPropertyOrder({ "id", "name", "status", "createdAt", "updatedAt", "members" })
public class ResponseGetGroup {

    private final Long id;
    private final String name;
    private final String status;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final List<ResponseGetGroupMemberItem> members;

    public ResponseGetGroup(Group group, List<GroupMember> memberList) {
        this.id = group.getId();
        this.name = group.getName();
        this.status = group.getStatus().name();
        this.createdAt = group.getCreatedAt();
        this.updatedAt = group.getUpdatedAt();
        this.members = memberList.stream().map(ResponseGetGroupMemberItem::new).toList();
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

    public List<ResponseGetGroupMemberItem> getMembers() {
        return members;
    }
}
