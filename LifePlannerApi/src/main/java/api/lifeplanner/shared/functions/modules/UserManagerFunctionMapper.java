package api.lifeplanner.shared.functions.modules;

import api.lifeplanner.shared.annotations.FunctionAnnotation;
import api.lifeplanner.shared.annotations.ModuleAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Description: Function catalog mapper for the User Manager API module.
 */

@ModuleAnnotation(module = EnumModules.USR)
public final class UserManagerFunctionMapper {

    private UserManagerFunctionMapper() { }

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_USER,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.USER,
        name = "List users",
        description = "Allows listing and viewing users."
    )
    private static final String GET_USER = EnumTypeEndpoint.GET_USER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_USER,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.USER,
        name = "Update user",
        description = "Allows updating users."
    )
    private static final String PUT_USER = EnumTypeEndpoint.PUT_USER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_USER,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.USER,
        name = "Delete user",
        description = "Allows deleting users."
    )
    private static final String DELETE_USER = EnumTypeEndpoint.DELETE_USER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_GROUP,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.GROUP,
        name = "List groups",
        description = "Allows listing and viewing groups."
    )
    private static final String GET_GROUP = EnumTypeEndpoint.GET_GROUP;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_GROUP,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.GROUP,
        name = "Create group",
        description = "Allows creating groups."
    )
    private static final String POST_GROUP = EnumTypeEndpoint.POST_GROUP;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_GROUP,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.GROUP,
        name = "Update group",
        description = "Allows updating groups."
    )
    private static final String PUT_GROUP = EnumTypeEndpoint.PUT_GROUP;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_GROUP,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.GROUP,
        name = "Delete group",
        description = "Allows deleting groups."
    )
    private static final String DELETE_GROUP = EnumTypeEndpoint.DELETE_GROUP;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_GROUP_MEMBER,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.GROUP_MEMBER,
        name = "Add group member",
        description = "Allows adding members to a group."
    )
    private static final String POST_GROUP_MEMBER = EnumTypeEndpoint.POST_GROUP_MEMBER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_GROUP_MEMBER,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.GROUP_MEMBER,
        name = "Update group member",
        description = "Allows updating group members."
    )
    private static final String PUT_GROUP_MEMBER = EnumTypeEndpoint.PUT_GROUP_MEMBER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_GROUP_MEMBER,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.GROUP_MEMBER,
        name = "Remove group member",
        description = "Allows removing members from a group."
    )
    private static final String DELETE_GROUP_MEMBER = EnumTypeEndpoint.DELETE_GROUP_MEMBER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_MODULE_USER,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.MODULE_USER,
        name = "List module users",
        description = "Allows listing user-module links."
    )
    private static final String GET_MODULE_USER = EnumTypeEndpoint.GET_MODULE_USER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_MODULE_USER,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.MODULE_USER,
        name = "Link module user",
        description = "Allows linking users to modules."
    )
    private static final String POST_MODULE_USER = EnumTypeEndpoint.POST_MODULE_USER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_MODULE_USER,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.MODULE_USER,
        name = "Unlink module user",
        description = "Allows unlinking users from modules."
    )
    private static final String DELETE_MODULE_USER = EnumTypeEndpoint.DELETE_MODULE_USER;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_USER_FUNCTION,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.USER_FUNCTION,
        name = "List user functions",
        description = "Allows listing user-function grants."
    )
    private static final String GET_USER_FUNCTION = EnumTypeEndpoint.GET_USER_FUNCTION;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_USER_FUNCTION,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.USER_FUNCTION,
        name = "Grant user functions",
        description = "Allows granting functions to users."
    )
    private static final String POST_USER_FUNCTION = EnumTypeEndpoint.POST_USER_FUNCTION;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_USER_FUNCTION,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.USER_FUNCTION,
        name = "Revoke user functions",
        description = "Allows revoking functions from users."
    )
    private static final String DELETE_USER_FUNCTION = EnumTypeEndpoint.DELETE_USER_FUNCTION;
}
