package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.TaskRecurrence;
import api.lifeplanner.shared.enums.modules.tsk.EnumTaskRecurrenceInterval;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Table: tsk_task_recurrences
 * Description: DAO for {@link TaskRecurrence} rows in tsk_task_recurrences.
 */

@Repository
public interface TaskRecurrenceDao extends JpaRepository<TaskRecurrence, Long>, JpaSpecificationExecutor<TaskRecurrence> {

    SpecDateAxis<TaskRecurrence> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<TaskRecurrence> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    boolean existsByMotherTask_Id(Long motherTaskId);

    static Specification<TaskRecurrence> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<TaskRecurrence> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<TaskRecurrence> selectWhereMotherTaskId(Long motherTaskId) {
        return (root, query, cb) -> cb.equal(root.get("motherTask").get("id"), motherTaskId);
    }

    static Specification<TaskRecurrence> selectWhereActive(Boolean active) {
        return (root, query, cb) -> cb.equal(root.get("active"), active);
    }

    static Specification<TaskRecurrence> selectWhereIntervalUnit(EnumTaskRecurrenceInterval intervalUnit) {
        return (root, query, cb) -> cb.equal(root.get("intervalUnit"), intervalUnit);
    }
}