package api.lifeplanner.models.enums.api;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum responsible for containing field names shared by the API structure.
 */

public enum EnumTypeField {

    ID("id"),
    NAME("name"),
    USERNAME("username"),
    EMAIL("email"),
    CPF("cpf"),
    CNPJ("cnpj"),
    PASSWORD("password"),
    STATUS("status"),
    ROLE("role"),
    PLAN("plan"),
    USER_ID("userId"),
    MODULE_ID("moduleId"),
    MODULES_ID("modulesId"),
    GROUP_ID("groupId"),
    COLOR("color"),
    DESCRIPTION("description"),
    PRIORITY("priority"),
    START_DATE("startDate"),
    DUE_DATE("dueDate"),
    COMPLETED_AT("completedAt"),
    TITLE("title"),
    SPRINT_ID("sprintId"),
    TASK_ID("taskId"),
    TAG_ID("tagId"),
    TYPE("type"),
    ORIGIN_TASK_ID("originTaskId"),
    TARGET_TASK_ID("targetTaskId"),
    ENDPOINT("endpoint"),
    METHOD("method"),
    STATUS_CODE("statusCode"),
    DURATION("duration"),
    RELATED_ID("relatedId"),
    IP("ip"),
    ERROR_CODE("errorCode"),
    CREATED_AT("createdAt"),
    CREATED_FROM("createdFrom"),
    CREATED_TO("createdTo"),
    CREATED_LAST_DAYS("createdLastDays"),
    UPDATED_AT("updatedAt"),
    UPDATED_FROM("updatedFrom"),
    UPDATED_TO("updatedTo"),
    UPDATED_LAST_DAYS("updatedLastDays");

    private final String value;

    EnumTypeField(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
