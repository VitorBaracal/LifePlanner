package api.lifeplanner.models.enums.api;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum responsible for storing API endpoint paths.
 */

public final class EnumTypeEndpoint {

    public static final String ENDPOINT_PREFIX = "/api/v1/";

    public static final String AUTH = ENDPOINT_PREFIX + "auth";

    public static final String GET_USER = ENDPOINT_PREFIX + "getUser";
    public static final String POST_USER = ENDPOINT_PREFIX + "postUser";
    public static final String PUT_USER = ENDPOINT_PREFIX + "putUser";
    public static final String DELETE_USER = ENDPOINT_PREFIX + "deleteUser";

    public static final String GET_MODULE_USER = ENDPOINT_PREFIX + "getModuleUser";
    public static final String POST_MODULE_USER = ENDPOINT_PREFIX + "postModuleUser";
    public static final String DELETE_MODULE_USER = ENDPOINT_PREFIX + "deleteModuleUser";

    public static final String GET_LOG = ENDPOINT_PREFIX + "getLog";

    public static final String GET_GROUP = ENDPOINT_PREFIX + "getGroup";
    public static final String POST_GROUP = ENDPOINT_PREFIX + "postGroup";
    public static final String PUT_GROUP = ENDPOINT_PREFIX + "putGroup";
    public static final String DELETE_GROUP = ENDPOINT_PREFIX + "deleteGroup";

    public static final String POST_GROUP_MEMBER = ENDPOINT_PREFIX + "postGroupMember";
    public static final String PUT_GROUP_MEMBER = ENDPOINT_PREFIX + "putGroupMember";
    public static final String DELETE_GROUP_MEMBER = ENDPOINT_PREFIX + "deleteGroupMember";

    public static final String GET_TAG = ENDPOINT_PREFIX + "getTag";
    public static final String POST_TAG = ENDPOINT_PREFIX + "postTag";
    public static final String PUT_TAG = ENDPOINT_PREFIX + "putTag";
    public static final String DELETE_TAG = ENDPOINT_PREFIX + "deleteTag";

    public static final String GET_SPRINT = ENDPOINT_PREFIX + "getSprint";
    public static final String POST_SPRINT = ENDPOINT_PREFIX + "postSprint";
    public static final String PUT_SPRINT = ENDPOINT_PREFIX + "putSprint";
    public static final String DELETE_SPRINT = ENDPOINT_PREFIX + "deleteSprint";

    public static final String GET_TASK = ENDPOINT_PREFIX + "getTask";
    public static final String POST_TASK = ENDPOINT_PREFIX + "postTask";
    public static final String PUT_TASK = ENDPOINT_PREFIX + "putTask";
    public static final String DELETE_TASK = ENDPOINT_PREFIX + "deleteTask";

    public static final String POST_TASK_TAG = ENDPOINT_PREFIX + "postTaskTag";
    public static final String DELETE_TASK_TAG = ENDPOINT_PREFIX + "deleteTaskTag";

    public static final String GET_TASK_DEPENDENCY = ENDPOINT_PREFIX + "getTaskDependency";
    public static final String POST_TASK_DEPENDENCY = ENDPOINT_PREFIX + "postTaskDependency";
    public static final String DELETE_TASK_DEPENDENCY = ENDPOINT_PREFIX + "deleteTaskDependency";

    private EnumTypeEndpoint() { }
}
