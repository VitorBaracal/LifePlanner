package api.lifeplanner.controllers.modules.usr;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.api.EnumTypeEndpoint;
import api.lifeplanner.models.structures.base.BaseResponse;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.handler.HandlerPostGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures.RequestPostGroupMember;
import api.lifeplanner.services.usr.groupmember.webServicePostGroupMember.structures.ResponsePostGroupMember;
import org.springframework.web.bind.annotation.PostMapping;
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

    public GroupMemberController(HandlerPostGroupMember handlerPostGroupMember) {
        this.handlerPostGroupMember = handlerPostGroupMember;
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
}
