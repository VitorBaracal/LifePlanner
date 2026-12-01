package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.TaskActivityLog;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskActivityAction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Table: tsk_task_activity_logs
 * Description: DAO for {@link TaskActivityLog} rows with optional {@link Specification} filters.
 */

@Repository
public interface TaskActivityLogDao extends JpaRepository<TaskActivityLog, Long>, JpaSpecificationExecutor<TaskActivityLog> {

    SpecDateAxis<TaskActivityLog> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    void deleteByTaskId(Long taskId);

    static Specification<TaskActivityLog> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<TaskActivityLog> selectWhereTaskId(Long taskId) {
        return (root, query, cb) -> cb.equal(root.get("taskId"), taskId);
    }

    static Specification<TaskActivityLog> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<TaskActivityLog> selectWhereAction(String action) {
        EnumTaskActivityAction value = EnumTaskActivityAction.valueOf(action.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("action"), value);
    }

    static Specification<TaskActivityLog> selectWhereEntity(String entity) {
        EnumEntity value = EnumEntity.valueOf(entity.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("entity"), value);
    }

    static Specification<TaskActivityLog> selectWhereObjectId(Long objectId) {
        return (root, query, cb) -> cb.equal(root.get("objectId"), objectId);
    }
}
