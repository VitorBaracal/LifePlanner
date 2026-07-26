package api.lifeplanner.controllers.modules.usr;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.handler.HandlerPostGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures.RequestPostGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures.ResponsePostGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePutGroupMember.handler.HandlerPutGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePutGroupMember.structures.RequestPutGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePutGroupMember.structures.ResponsePutGroupMember;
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

    public GroupMemberController(
        HandlerPostGroupMember handlerPostGroupMember,
        HandlerPutGroupMember handlerPutGroupMember
    ) {
        this.handlerPostGroupMember = handlerPostGroupMember;
        this.handlerPutGroupMember = handlerPutGroupMember;
    }

    /**
     * Web Service Post Group Member
     */

    @PostMapping(EnumTypeEndpoint.WEB_SERVICE_POST_GROUP_MEMBER)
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

    @PutMapping(EnumTypeEndpoint.WEB_SERVICE_PUT_GROUP_MEMBER)
    public BaseResponse<List<ResponsePutGroupMember>> putGroupMember(
        @RequestBody(required = true) RequestPutGroupMember request,
        @RequestAttribute("user") User currentUser
    ) {
        request.validate();
        ResponsePutGroupMember response = handlerPutGroupMember.execute(request, currentUser);
        return BaseResponse.successList(List.of(response));
    }
}
