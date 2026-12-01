package api.lifeplanner.modules.services.tsk.taskActivity.support;

import api.lifeplanner.models.dao.modules.tsk.TaskActivityLogDao;
import api.lifeplanner.models.entities.modules.tsk.TaskActivityLog;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskActivityAction;
import api.lifeplanner.shared.utils.modules.FieldChange;
import api.lifeplanner.shared.utils.modules.FieldDiff;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Description: Synchronous recorder for append-only task activity rows (same pattern as TaskRecurrenceService).
 */

@Service
public class TaskActivityLogService {

    private final TaskActivityLogDao taskActivityLogDao;
    private final ObjectMapper objectMapper;

    public TaskActivityLogService(TaskActivityLogDao taskActivityLogDao, ObjectMapper objectMapper) {
        this.taskActivityLogDao = taskActivityLogDao;
        this.objectMapper = objectMapper;
    }

    public void record(
        Long taskId,
        User actor,
        EnumTaskActivityAction action,
        EnumEntity entity,
        Long objectId,
        FieldDiff diff
    ) {
        record(taskId, actor, action, entity, objectId, diff, null);
    }

    public void record(
        Long taskId,
        User actor,
        EnumTaskActivityAction action,
        EnumEntity entity,
        Long objectId,
        FieldDiff diff,
        Map<String, Object> context
    ) {
        List<FieldChange> changes = diff == null ? List.of() : diff.build();

        TaskActivityLog log = new TaskActivityLog();
        log.setTaskId(taskId);
        log.setUser(actor);
        log.setAction(action);
        log.setEntity(entity);
        log.setObjectId(objectId);
        log.setChanges(writeJson(changes));
        log.setContext(context == null || context.isEmpty() ? null : writeJson(context));
        taskActivityLogDao.save(log);
    }

    public List<FieldChange> readChanges(String json) {
        if (json == null || json.isBlank()) {
            return List.of();
        }
        return objectMapper.readValue(
            json,
            objectMapper.getTypeFactory().constructCollectionType(List.class, FieldChange.class)
        );
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> readContext(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        return objectMapper.readValue(json, Map.class);
    }

    private String writeJson(Object value) {
        return objectMapper.writeValueAsString(value);
    }
}
