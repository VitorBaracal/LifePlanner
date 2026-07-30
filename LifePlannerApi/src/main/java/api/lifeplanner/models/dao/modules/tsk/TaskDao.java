package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created at: 05/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Table: tsk_tasks
 * Description: DAO for {@link Task} rows in tsk_tasks, with optional {@link Specification} filters and Spring Data access.
 */

@Repository
public interface TaskDao extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

    SpecDateAxis<Task> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<Task> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    boolean existsBySprint_IdAndTitleIgnoreCase(Long sprintId, String title);

    boolean existsBySprint_IdAndTitleIgnoreCaseAndIdNot(Long sprintId, String title, Long id);

    static Specification<Task> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<Task> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<Task> selectWhereGroupId(Long groupId) {
        return (root, query, cb) -> cb.equal(root.get("group").get("id"), groupId);
    }

    static Specification<Task> selectWhereSprintId(Long sprintId) {
        return (root, query, cb) -> cb.equal(root.get("sprint").get("id"), sprintId);
    }

    static Specification<Task> selectWhereTitle(String title) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
    }

    static Specification<Task> selectWhereStatus(EnumTaskStatus status) {
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    static Specification<Task> selectWherePriority(EnumTaskPriority priority) {
        return (root, query, cb) -> cb.equal(root.get("priority"), priority);
    }

    static Specification<Task> selectWhereStartDate(String startDate) {
        LocalDateTime dateTime = LocalDateTime.parse(startDate, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("startDate"), dateTime);
    }

    static Specification<Task> selectWhereDueDate(String dueDate) {
        LocalDateTime dateTime = LocalDateTime.parse(dueDate, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("dueDate"), dateTime);
    }

    static Specification<Task> selectWhereCompletedAt(String completedAt) {
        LocalDateTime dateTime = LocalDateTime.parse(completedAt, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("completedAt"), dateTime);
    }
}
