package api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.models.structures.base.BaseRequest;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for POST GroupMember (Usr). Caller must be OWNER or MANAGER. Role cannot be OWNER.
 */

public class RequestPostGroupMember extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.GROUP_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the group to add the member to."
    )
    private Long groupId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.USER_ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the user to be added as a member."
    )
    private Long userId;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ROLE,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumGroupMemberRole.class,
        length = 0,
        description = "Role to assign to the new member (MEMBER or MANAGER). Defaults to MEMBER. Cannot be OWNER."
    )
    private String role;

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
