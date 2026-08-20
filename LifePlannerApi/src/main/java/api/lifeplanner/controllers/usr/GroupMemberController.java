package api.lifeplanner.controllers.usr;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.structures.base.BaseResponse;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.handler.HandlerDeleteGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures.RequestDeleteGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.delete.structures.ResponseDeleteGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.post.handler.HandlerPostGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.post.structures.RequestPostGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.post.structures.ResponsePostGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.handler.HandlerPutGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.structures.RequestPutGroupMember;
import api.lifeplanner.modules.endpoints.usr.groupMember.put.structures.ResponsePutGroupMember;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: Controller for GroupMember resource API endpoints (add, update, remove members from a group).
 */

@RestController
public class GroupMemberController {

    private final HandlerPostGroupMember handlerPostGroupMember;
    private final HandlerPutGroupMember handlerPutGroupMember;
    private final HandlerDeleteGroupMember handlerDeleteGroupMember;

    public GroupMemberController(
        HandlerPostGroupMember handlerPostGroupMember,
        HandlerPutGroupMember handlerPutGroupMember,
        HandlerDeleteGroupMember handlerDeleteGroupMember
    ) {
        this.handlerPostGroupMember = handlerPostGroupMember;
        this.handlerPutGroupMember = handlerPutGroupMember;
        this.handlerDeleteGroupMember = handlerDeleteGroupMember;
    }

    /**
     * Web Service Post Group Member
     */

    @PostMapping(EnumTypeEndpoint.POST_GROUP_MEMBER)
    public BaseResponse<List<ResponsePostGroupMember>> postGroupMember(
        @RequestBody(required = true) RequestPostGroupMember request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePostGroupMember response = handlerPostGroupMember.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Put Group Member
     */

    @PutMapping(EnumTypeEndpoint.PUT_GROUP_MEMBER)
    public BaseResponse<List<ResponsePutGroupMember>> putGroupMember(
        @RequestBody(required = true) RequestPutGroupMember request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutGroupMember response = handlerPutGroupMember.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }

    /**
     * Web Service Delete Group Member
     */

    @DeleteMapping(EnumTypeEndpoint.DELETE_GROUP_MEMBER)
    public BaseResponse<List<ResponseDeleteGroupMember>> deleteGroupMember(
        @RequestBody(required = true) RequestDeleteGroupMember request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponseDeleteGroupMember response = handlerDeleteGroupMember.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
