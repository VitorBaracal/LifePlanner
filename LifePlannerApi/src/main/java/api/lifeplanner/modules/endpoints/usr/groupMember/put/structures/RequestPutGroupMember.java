package api.lifeplanner.modules.endpoints.usr.groupMember.put.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for PUT GroupMember (Usr). Caller must be OWNER or MANAGER. The OWNER member cannot be edited.
 */

public class RequestPutGroupMember extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the GroupMember record to update."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ROLE,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumGroupMemberRole.class,
        length = 0,
        description = "New role for the member (MEMBER or MANAGER). Cannot be set to OWNER."
    )
    private String role;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumUserStatus.class,
        length = 0,
        description = "New status for the membership (ACTIVE or INACTIVE)."
    )
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
