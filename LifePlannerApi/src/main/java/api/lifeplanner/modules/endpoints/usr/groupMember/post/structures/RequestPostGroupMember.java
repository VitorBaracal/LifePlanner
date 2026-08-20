package api.lifeplanner.modules.endpoints.usr.groupMember.post.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for POST GroupMember (Usr). Caller must be OWNER or MANAGER. Role cannot be OWNER.
 */

public class RequestPostGroupMember extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.GROUP,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the group to add the member to."
    )
    private Long group;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the user to be added as a member."
    )
    private Long user;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ROLE,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumGroupMemberRole.class,
        length = 0,
        description = "Role to assign to the new member (MEMBER or MANAGER). Defaults to MEMBER. Cannot be OWNER."
    )
    private String role;

    public Long getGroup() {
        return group;
    }

    public void setGroup(Long group) {
        this.group = group;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
