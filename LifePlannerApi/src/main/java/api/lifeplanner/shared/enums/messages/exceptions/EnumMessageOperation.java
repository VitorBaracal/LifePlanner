package api.lifeplanner.shared.enums.messages.exceptions;

import java.util.Arrays;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum containing error messages for OperationException (business rule violations and invalid operations).
 */

public enum EnumMessageOperation {

    OEX00000("OEX00000", "Generic operation error."),
    OEX00001("OEX00001", "ApiKey not registered."),
    OEX00002("OEX00002", "This email is already registered."),
    OEX00003("OEX00003", "This username is already registered."),
    OEX00004("OEX00004", "User not found with the provided ID."),
    OEX00005("OEX00005", "This cpf is already registered."),
    OEX00006("OEX00006", "This cnpj is already registered."),
    OEX00007("OEX00007", "Module not found with the provided ID: %s."),
    OEX00008("OEX00008", "Module-user relationship not found with the provided ID."),
    OEX00009("OEX00009", "All provided modules are already linked to this user."),
    OEX00010("OEX00010", "Tag not found with the provided ID."),
    OEX00011("OEX00011", "A tag with this name already exists for this user and module context."),
    OEX00012("OEX00012", "Sprint not found with the provided ID."),
    OEX00013("OEX00013", "A group with this name already exists."),
    OEX00014("OEX00014", "Due date must be a valid ISO-8601 timestamp and must be in the future."),
    OEX00015("OEX00015", "Start date must be a valid ISO-8601 timestamp and must be in the future."),
    OEX00016("OEX00016", "When both are set, start date must not be after due date."),
    OEX00017("OEX00017", "A sprint with this name already exists for this user."),
    OEX00020("OEX00020", "Group not found with the provided ID."),
    OEX00021("OEX00021", "You do not have permission to edit this group. Required role: OWNER."),
    OEX00022("OEX00022", "Your plan does not allow creating groups. An ENTERPRISE plan is required."),
    OEX00024("OEX00024", "You do not have permission to manage group members. Required role: OWNER or MANAGER."),
    OEX00025("OEX00025", "This user is already a member of a group."),
    OEX00026("OEX00026", "Cannot assign the OWNER role when adding a new member."),
    OEX00027("OEX00027", "Group member not found with the provided ID."),
    OEX00028("OEX00028", "Cannot modify or remove the group OWNER."),
    OEX00029("OEX00029", "You already belong to a group. A user can only have one group."),
    OEX00031("OEX00031", "The sprint does not belong to the selected user."),
    OEX00032("OEX00032", "A task with this title already exists in this sprint."),
    OEX00033("OEX00033", "Cannot create or update tasks in a sprint that is already finished."),
    OEX00034("OEX00034", "Cannot attach a task to a parent task that is already finished."),
    OEX00035("OEX00035", "Task not found with the provided ID."),
    OEX00037("OEX00037", "Cannot finish task while child tasks in the subtree are still pending or in progress."),
    OEX00038("OEX00038", "Cannot modify task while a parent task is already finished."),
    OEX00039("OEX00039", "Task-tag relationship not found with the provided ID."),
    OEX00040("OEX00040", "This tag is already linked to the task."),
    OEX00041("OEX00041", "Tag does not belong to the same user as the task."),
    OEX00042("OEX00042", "Invalid email or password."),
    OEX00043("OEX00043", "Task dependency not found with the provided ID."),
    OEX00044("OEX00044", "A dependency already exists for this origin, target, and type."),
    OEX00045("OEX00045", "Task already has a parent (CHILDREN dependency)."),
    OEX00046("OEX00046", "Invalid dependency: cycle or self-reference detected."),
    OEX00049("OEX00049", "Origin and target tasks must belong to the same sprint and user."),
    OEX00050("OEX00050", "Task recurrence not found with the provided ID."),
    OEX00051("OEX00051", "This task already belongs to a recurrence series."),
    OEX00052("OEX00052", "Horizon must be between 1 and 12."),
    OEX00053("OEX00053", "Interval value must be at least 1."),
    OEX00054("OEX00054", "Cannot create recurrence occurrences beyond the series end date."),
    OEX00055("OEX00055", "Task is already finished."),
    OEX00056("OEX00056", "Use finishTask to finish a task. FINISHED is not accepted on putTask."),
    OEX00057("OEX00057", "Task checklist not found with the provided ID."),
    OEX00058("OEX00058", "Task checklist item not found with the provided ID."),
    OEX00059("OEX00059", "Function not found in catalog mapper for code: %s."),
    OEX00060("OEX00060", "Admin role required for this operation."),
    OEX00061("OEX00061", "Function not found with the provided ID: %s."),
    OEX00062("OEX00062", "All provided functions are already linked to this user."),
    OEX00063("OEX00063", "None of the provided functions are linked to this user."),
    OEX00064("OEX00064", "You do not have permission to access function: %s.");

    private final String code;
    private final String template;

    EnumMessageOperation(String code, String template) {
        this.code = code;
        this.template = template;
    }

    public String getCode() {
        return code;
    }

    public String format(Object... params) {
        return String.format(template, params);
    }

    public static EnumMessageOperation fromCode(String code) {
        return Arrays.stream(values())
            .filter(message -> message.code.equals(code))
            .findFirst()
            .orElse(OEX00000);
    }
}
