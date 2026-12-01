package api.lifeplanner.shared.functions.modules;

import api.lifeplanner.shared.annotations.FunctionAnnotation;
import api.lifeplanner.shared.annotations.ModuleAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Function catalog mapper for the Task Manager product module.
 */

@ModuleAnnotation(module = EnumModules.TSK)
public final class TaskManagerFunctionMapper {

    private TaskManagerFunctionMapper() { }

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_SPRINT,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.SPRINT,
        name = "List sprints",
        description = "Allows listing and viewing sprints."
    )
    private static final String GET_SPRINT = EnumTypeEndpoint.GET_SPRINT;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_SPRINT,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.SPRINT,
        name = "Create sprint",
        description = "Allows creating sprints."
    )
    private static final String POST_SPRINT = EnumTypeEndpoint.POST_SPRINT;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_SPRINT,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.SPRINT,
        name = "Update sprint",
        description = "Allows updating sprints."
    )
    private static final String PUT_SPRINT = EnumTypeEndpoint.PUT_SPRINT;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_SPRINT,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.SPRINT,
        name = "Delete sprint",
        description = "Allows deleting sprints."
    )
    private static final String DELETE_SPRINT = EnumTypeEndpoint.DELETE_SPRINT;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TASK,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TASK,
        name = "List tasks",
        description = "Allows listing and viewing tasks."
    )
    private static final String GET_TASK = EnumTypeEndpoint.GET_TASK;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TASK,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK,
        name = "Create task",
        description = "Allows creating tasks."
    )
    private static final String POST_TASK = EnumTypeEndpoint.POST_TASK;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_TASK,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.TASK,
        name = "Update task",
        description = "Allows updating tasks."
    )
    private static final String PUT_TASK = EnumTypeEndpoint.PUT_TASK;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TASK,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TASK,
        name = "Delete task",
        description = "Allows deleting tasks."
    )
    private static final String DELETE_TASK = EnumTypeEndpoint.DELETE_TASK;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.FINISH_TASK,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK,
        name = "Finish task",
        description = "Allows finishing tasks."
    )
    private static final String FINISH_TASK = EnumTypeEndpoint.FINISH_TASK;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TASK_ACTIVITY_LOG,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TASK_ACTIVITY_LOG,
        name = "List task activity logs",
        description = "Allows listing the activity timeline of a task."
    )
    private static final String GET_TASK_ACTIVITY_LOG = EnumTypeEndpoint.GET_TASK_ACTIVITY_LOG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TASK_DEPENDENCY,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TASK_DEPENDENCY,
        name = "List task dependencies",
        description = "Allows listing task dependencies."
    )
    private static final String GET_TASK_DEPENDENCY = EnumTypeEndpoint.GET_TASK_DEPENDENCY;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TASK_DEPENDENCY,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK_DEPENDENCY,
        name = "Create task dependency",
        description = "Allows creating task dependencies."
    )
    private static final String POST_TASK_DEPENDENCY = EnumTypeEndpoint.POST_TASK_DEPENDENCY;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TASK_DEPENDENCY,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TASK_DEPENDENCY,
        name = "Delete task dependency",
        description = "Allows deleting task dependencies."
    )
    private static final String DELETE_TASK_DEPENDENCY = EnumTypeEndpoint.DELETE_TASK_DEPENDENCY;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TASK_RECURRENCE,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TASK_RECURRENCE,
        name = "List task recurrences",
        description = "Allows listing task recurrences."
    )
    private static final String GET_TASK_RECURRENCE = EnumTypeEndpoint.GET_TASK_RECURRENCE;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TASK_RECURRENCE,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK_RECURRENCE,
        name = "Create task recurrence",
        description = "Allows creating task recurrences."
    )
    private static final String POST_TASK_RECURRENCE = EnumTypeEndpoint.POST_TASK_RECURRENCE;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_TASK_RECURRENCE,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.TASK_RECURRENCE,
        name = "Update task recurrence",
        description = "Allows updating task recurrences."
    )
    private static final String PUT_TASK_RECURRENCE = EnumTypeEndpoint.PUT_TASK_RECURRENCE;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TASK_RECURRENCE,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TASK_RECURRENCE,
        name = "Delete task recurrence",
        description = "Allows deleting task recurrences."
    )
    private static final String DELETE_TASK_RECURRENCE = EnumTypeEndpoint.DELETE_TASK_RECURRENCE;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TASK_CHECKLIST,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TASK_CHECKLIST,
        name = "List task checklists",
        description = "Allows listing task checklists."
    )
    private static final String GET_TASK_CHECKLIST = EnumTypeEndpoint.GET_TASK_CHECKLIST;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TASK_CHECKLIST,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK_CHECKLIST,
        name = "Create task checklist",
        description = "Allows creating task checklists."
    )
    private static final String POST_TASK_CHECKLIST = EnumTypeEndpoint.POST_TASK_CHECKLIST;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_TASK_CHECKLIST,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.TASK_CHECKLIST,
        name = "Update task checklist",
        description = "Allows updating task checklists."
    )
    private static final String PUT_TASK_CHECKLIST = EnumTypeEndpoint.PUT_TASK_CHECKLIST;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TASK_CHECKLIST,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TASK_CHECKLIST,
        name = "Delete task checklist",
        description = "Allows deleting task checklists."
    )
    private static final String DELETE_TASK_CHECKLIST = EnumTypeEndpoint.DELETE_TASK_CHECKLIST;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TASK_CHECKLIST_ITEM,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TASK_CHECKLIST_ITEM,
        name = "List task checklist items",
        description = "Allows listing task checklist items."
    )
    private static final String GET_TASK_CHECKLIST_ITEM = EnumTypeEndpoint.GET_TASK_CHECKLIST_ITEM;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TASK_CHECKLIST_ITEM,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK_CHECKLIST_ITEM,
        name = "Create task checklist item",
        description = "Allows creating task checklist items."
    )
    private static final String POST_TASK_CHECKLIST_ITEM = EnumTypeEndpoint.POST_TASK_CHECKLIST_ITEM;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_TASK_CHECKLIST_ITEM,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.TASK_CHECKLIST_ITEM,
        name = "Update task checklist item",
        description = "Allows updating task checklist items."
    )
    private static final String PUT_TASK_CHECKLIST_ITEM = EnumTypeEndpoint.PUT_TASK_CHECKLIST_ITEM;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TASK_CHECKLIST_ITEM,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TASK_CHECKLIST_ITEM,
        name = "Delete task checklist item",
        description = "Allows deleting task checklist items."
    )
    private static final String DELETE_TASK_CHECKLIST_ITEM = EnumTypeEndpoint.DELETE_TASK_CHECKLIST_ITEM;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TASK_TAG,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TASK_TAG,
        name = "Link task tag",
        description = "Allows linking tags to tasks."
    )
    private static final String POST_TASK_TAG = EnumTypeEndpoint.POST_TASK_TAG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TASK_TAG,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TASK_TAG,
        name = "Unlink task tag",
        description = "Allows unlinking tags from tasks."
    )
    private static final String DELETE_TASK_TAG = EnumTypeEndpoint.DELETE_TASK_TAG;
}
