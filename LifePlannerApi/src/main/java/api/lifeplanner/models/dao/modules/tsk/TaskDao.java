package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskPriority;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;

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

    List<Task> findByRecurrence_Id(Long recurrenceId);

    @Query("""
        SELECT COUNT(t)
        FROM Task t
        WHERE t.recurrence.id = :recurrenceId
          AND t.status NOT IN :statuses
          AND NOT EXISTS (
              SELECT 1
              FROM TaskDependency d
              WHERE d.targetTask = t
                AND d.type = :childrenType
          )
        """)
    long countOpenSeriesRoots(
        @Param("recurrenceId") Long recurrenceId,
        @Param("statuses") Collection<EnumTaskStatus> statuses,
        @Param("childrenType") EnumTaskDependencyType childrenType
    );

    @Query("""
        SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END
        FROM Task t
        WHERE t.sprint.id = :sprintId
          AND LOWER(t.title) = LOWER(:title)
          AND (t.recurrence.id IS NULL OR t.recurrence.id <> :recurrenceId)
        """)
    boolean existsTitleConflictOutsideSeries(
        @Param("sprintId") Long sprintId,
        @Param("title") String title,
        @Param("recurrenceId") Long recurrenceId
    );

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

    static Specification<Task> selectWhereRecurrenceId(Long recurrenceId) {
        return (root, query, cb) -> cb.equal(root.get("recurrence").get("id"), recurrenceId);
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
