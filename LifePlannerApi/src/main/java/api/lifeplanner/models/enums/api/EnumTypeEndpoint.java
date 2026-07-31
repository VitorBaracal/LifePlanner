package api.lifeplanner.models.enums.api;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum responsible for storing API endpoint paths.
 */

public final class EnumTypeEndpoint {

    public static final String ENDPOINT_PREFIX = "/api/v1/";

    public static final String WEB_SERVICE_POST_AUTH = ENDPOINT_PREFIX + "webServicePostAuth";

    public static final String WEB_SERVICE_GET_USER = ENDPOINT_PREFIX + "webServiceGetUser";
    public static final String WEB_SERVICE_POST_USER = ENDPOINT_PREFIX + "webServicePostUser";
    public static final String WEB_SERVICE_PUT_USER = ENDPOINT_PREFIX + "webServicePutUser";
    public static final String WEB_SERVICE_DELETE_USER = ENDPOINT_PREFIX + "webServiceDeleteUser";

    public static final String WEB_SERVICE_GET_MODULE_USER = ENDPOINT_PREFIX + "webServiceGetModuleUser";
    public static final String WEB_SERVICE_POST_MODULE_USER = ENDPOINT_PREFIX + "webServicePostModuleUser";
    public static final String WEB_SERVICE_DELETE_MODULE_USER = ENDPOINT_PREFIX + "webServiceDeleteModuleUser";

    public static final String WEB_SERVICE_GET_LOG = ENDPOINT_PREFIX + "webServiceGetLog";

    public static final String WEB_SERVICE_GET_GROUP = ENDPOINT_PREFIX + "webServiceGetGroup";
    public static final String WEB_SERVICE_POST_GROUP = ENDPOINT_PREFIX + "webServicePostGroup";
    public static final String WEB_SERVICE_PUT_GROUP = ENDPOINT_PREFIX + "webServicePutGroup";
    public static final String WEB_SERVICE_DELETE_GROUP = ENDPOINT_PREFIX + "webServiceDeleteGroup";

    public static final String WEB_SERVICE_POST_GROUP_MEMBER = ENDPOINT_PREFIX + "webServicePostGroupMember";
    public static final String WEB_SERVICE_PUT_GROUP_MEMBER = ENDPOINT_PREFIX + "webServicePutGroupMember";
    public static final String WEB_SERVICE_DELETE_GROUP_MEMBER = ENDPOINT_PREFIX + "webServiceDeleteGroupMember";

    public static final String WEB_SERVICE_GET_TAG = ENDPOINT_PREFIX + "webServiceGetTag";
    public static final String WEB_SERVICE_POST_TAG = ENDPOINT_PREFIX + "webServicePostTag";
    public static final String WEB_SERVICE_PUT_TAG = ENDPOINT_PREFIX + "webServicePutTag";
    public static final String WEB_SERVICE_DELETE_TAG = ENDPOINT_PREFIX + "webServiceDeleteTag";

    public static final String WEB_SERVICE_GET_SPRINT = ENDPOINT_PREFIX + "webServiceGetSprint";
    public static final String WEB_SERVICE_POST_SPRINT = ENDPOINT_PREFIX + "webServicePostSprint";
    public static final String WEB_SERVICE_PUT_SPRINT = ENDPOINT_PREFIX + "webServicePutSprint";
    public static final String WEB_SERVICE_DELETE_SPRINT = ENDPOINT_PREFIX + "webServiceDeleteSprint";

    public static final String WEB_SERVICE_GET_TASK = ENDPOINT_PREFIX + "webServiceGetTask";
    public static final String WEB_SERVICE_POST_TASK = ENDPOINT_PREFIX + "webServicePostTask";
    public static final String WEB_SERVICE_PUT_TASK = ENDPOINT_PREFIX + "webServicePutTask";
    public static final String WEB_SERVICE_DELETE_TASK = ENDPOINT_PREFIX + "webServiceDeleteTask";

    public static final String WEB_SERVICE_POST_TASK_TAG = ENDPOINT_PREFIX + "webServicePostTaskTag";
    public static final String WEB_SERVICE_DELETE_TASK_TAG = ENDPOINT_PREFIX + "webServiceDeleteTaskTag";

    public static final String WEB_SERVICE_GET_TASK_DEPENDENCY = ENDPOINT_PREFIX + "webServiceGetTaskDependency";
    public static final String WEB_SERVICE_POST_TASK_DEPENDENCY = ENDPOINT_PREFIX + "webServicePostTaskDependency";
    public static final String WEB_SERVICE_DELETE_TASK_DEPENDENCY = ENDPOINT_PREFIX + "webServiceDeleteTaskDependency";

    private EnumTypeEndpoint() { }
}
