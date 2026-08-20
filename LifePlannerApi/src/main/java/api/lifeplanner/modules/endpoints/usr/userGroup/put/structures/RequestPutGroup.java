package api.lifeplanner.modules.endpoints.usr.userGroup.put.structures;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: HTTP request DTO for PUT UserGroup (Usr). Carries the target group id and mutable fields. Only the OWNER or a system ADMIN may call this endpoint.
 */
public class RequestPutGroup extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.ID,
        type = EnumTypeData.LONG,
        required = true,
        length = 20,
        description = "Id of the group to update."
    )
    private Long id;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.NAME,
        type = EnumTypeData.STRING,
        required = false,
        length = 200,
        description = "New name for the group."
    )
    private String name;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.STATUS,
        type = EnumTypeData.ENUM,
        required = false,
        enumClass = EnumUserStatus.class,
        length = 0,
        description = "New status for the group."
    )
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
