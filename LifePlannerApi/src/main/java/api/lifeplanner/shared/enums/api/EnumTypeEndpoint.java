package api.lifeplanner.shared.enums.api;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: API endpoint paths aligned with {@code modules/endpoints/{module}/{entity}/{method}} packages.
 */

public final class EnumTypeEndpoint {

    public static final String ENDPOINT_PREFIX = "/api/v1/";

    /**
     * Module: Sys
     * Entity: Auth
     * Package: modules/endpoints/sys/auth
     */
    public static final String AUTH = ENDPOINT_PREFIX + "auth";

    /**
     * Module: Sys
     * Entity: Log
     * Package: modules/endpoints/sys/log
     */
    public static final String GET_LOG = ENDPOINT_PREFIX + "getLog";

    /**
     * Module: Sys
     * Entity: Tag
     * Package: modules/endpoints/sys/tag
     */
    public static final String GET_TAG = ENDPOINT_PREFIX + "getTag";
    public static final String POST_TAG = ENDPOINT_PREFIX + "postTag";
    public static final String PUT_TAG = ENDPOINT_PREFIX + "putTag";
    public static final String DELETE_TAG = ENDPOINT_PREFIX + "deleteTag";

    /**
     * Module: Sys
     * Entity: Function
     * Package: modules/endpoints/sys/function
     */
    public static final String POST_FUNCTION = ENDPOINT_PREFIX + "postFunction";
    public static final String GET_FUNCTION = ENDPOINT_PREFIX + "getFunction";

    /**
     * Module: Tsk
     * Entity: Sprint
     * Package: modules/endpoints/tsk/sprint
     */
    public static final String GET_SPRINT = ENDPOINT_PREFIX + "getSprint";
    public static final String POST_SPRINT = ENDPOINT_PREFIX + "postSprint";
    public static final String PUT_SPRINT = ENDPOINT_PREFIX + "putSprint";
    public static final String DELETE_SPRINT = ENDPOINT_PREFIX + "deleteSprint";

    /**
     * Module: Tsk
     * Entity: Task
     * Package: modules/endpoints/tsk/task
     */
    public static final String GET_TASK = ENDPOINT_PREFIX + "getTask";
    public static final String POST_TASK = ENDPOINT_PREFIX + "postTask";
    public static final String PUT_TASK = ENDPOINT_PREFIX + "putTask";
    public static final String DELETE_TASK = ENDPOINT_PREFIX + "deleteTask";
    public static final String FINISH_TASK = ENDPOINT_PREFIX + "finishTask";

    /**
     * Module: Tsk
     * Entity: TaskActivityLog
     * Package: modules/endpoints/tsk/taskActivityLog
     */
    public static final String GET_TASK_ACTIVITY_LOG = ENDPOINT_PREFIX + "getTaskActivityLog";

    /**
     * Module: Tsk
     * Entity: TaskDependency
     * Package: modules/endpoints/tsk/taskDependency
     */
    public static final String GET_TASK_DEPENDENCY = ENDPOINT_PREFIX + "getTaskDependency";
    public static final String POST_TASK_DEPENDENCY = ENDPOINT_PREFIX + "postTaskDependency";
    public static final String DELETE_TASK_DEPENDENCY = ENDPOINT_PREFIX + "deleteTaskDependency";

    /**
     * Module: Tsk
     * Entity: TaskRecurrence
     * Package: modules/endpoints/tsk/taskRecurrence
     */
    public static final String GET_TASK_RECURRENCE = ENDPOINT_PREFIX + "getTaskRecurrence";
    public static final String POST_TASK_RECURRENCE = ENDPOINT_PREFIX + "postTaskRecurrence";
    public static final String PUT_TASK_RECURRENCE = ENDPOINT_PREFIX + "putTaskRecurrence";
    public static final String DELETE_TASK_RECURRENCE = ENDPOINT_PREFIX + "deleteTaskRecurrence";

    /**
     * Module: Tsk
     * Entity: TaskChecklist
     * Package: modules/endpoints/tsk/taskChecklist
     */
    public static final String GET_TASK_CHECKLIST = ENDPOINT_PREFIX + "getTaskChecklist";
    public static final String POST_TASK_CHECKLIST = ENDPOINT_PREFIX + "postTaskChecklist";
    public static final String PUT_TASK_CHECKLIST = ENDPOINT_PREFIX + "putTaskChecklist";
    public static final String DELETE_TASK_CHECKLIST = ENDPOINT_PREFIX + "deleteTaskChecklist";

    /**
     * Module: Tsk
     * Entity: TaskChecklistItem
     * Package: modules/endpoints/tsk/taskChecklistItem
     */
    public static final String GET_TASK_CHECKLIST_ITEM = ENDPOINT_PREFIX + "getTaskChecklistItem";
    public static final String POST_TASK_CHECKLIST_ITEM = ENDPOINT_PREFIX + "postTaskChecklistItem";
    public static final String PUT_TASK_CHECKLIST_ITEM = ENDPOINT_PREFIX + "putTaskChecklistItem";
    public static final String DELETE_TASK_CHECKLIST_ITEM = ENDPOINT_PREFIX + "deleteTaskChecklistItem";

    /**
     * Module: Tsk
     * Entity: TaskTag
     * Package: modules/endpoints/tsk/taskTag
     */
    public static final String POST_TASK_TAG = ENDPOINT_PREFIX + "postTaskTag";
    public static final String DELETE_TASK_TAG = ENDPOINT_PREFIX + "deleteTaskTag";

    /**
     * Module: Usr
     * Entity: GroupMember
     * Package: modules/endpoints/usr/groupMember
     */
    public static final String POST_GROUP_MEMBER = ENDPOINT_PREFIX + "postGroupMember";
    public static final String PUT_GROUP_MEMBER = ENDPOINT_PREFIX + "putGroupMember";
    public static final String DELETE_GROUP_MEMBER = ENDPOINT_PREFIX + "deleteGroupMember";

    /**
     * Module: Usr
     * Entity: ModuleUser
     * Package: modules/endpoints/usr/moduleUser
     */
    public static final String GET_MODULE_USER = ENDPOINT_PREFIX + "getModuleUser";
    public static final String POST_MODULE_USER = ENDPOINT_PREFIX + "postModuleUser";
    public static final String DELETE_MODULE_USER = ENDPOINT_PREFIX + "deleteModuleUser";

    /**
     * Module: Usr
     * Entity: UserFunction
     * Package: modules/endpoints/usr/userFunction
     */
    public static final String GET_USER_FUNCTION = ENDPOINT_PREFIX + "getUserFunction";
    public static final String POST_USER_FUNCTION = ENDPOINT_PREFIX + "postUserFunction";
    public static final String DELETE_USER_FUNCTION = ENDPOINT_PREFIX + "deleteUserFunction";

    /**
     * Module: Usr
     * Entity: User
     * Package: modules/endpoints/usr/user
     */
    public static final String GET_USER = ENDPOINT_PREFIX + "getUser";
    public static final String POST_USER = ENDPOINT_PREFIX + "postUser";
    public static final String PUT_USER = ENDPOINT_PREFIX + "putUser";
    public static final String DELETE_USER = ENDPOINT_PREFIX + "deleteUser";

    /**
     * Module: Usr
     * Entity: Group
     * Package: modules/endpoints/usr/userGroup
     */
    public static final String GET_GROUP = ENDPOINT_PREFIX + "getGroup";
    public static final String POST_GROUP = ENDPOINT_PREFIX + "postGroup";
    public static final String PUT_GROUP = ENDPOINT_PREFIX + "putGroup";
    public static final String DELETE_GROUP = ENDPOINT_PREFIX + "deleteGroup";

    private EnumTypeEndpoint() { }
}
