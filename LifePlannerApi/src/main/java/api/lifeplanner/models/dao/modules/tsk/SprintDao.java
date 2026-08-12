package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.shared.enums.modules.tsk.EnumSprintPriority;
import api.lifeplanner.shared.enums.modules.tsk.EnumSprintStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Table: tsk_sprints
 * Description: DAO for {@link Sprint} rows in tsk_sprints, with optional {@link Specification} filters and Spring Data access.
 */

@Repository
public interface SprintDao extends JpaRepository<Sprint, Long>, JpaSpecificationExecutor<Sprint> {

    SpecDateAxis<Sprint> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<Sprint> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    boolean existsByUserIdAndNameIgnoreCase(Long userId, String name);

    boolean existsByUserIdAndNameIgnoreCaseAndIdNot(Long userId, String name, Long id);

    static Specification<Sprint> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<Sprint> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<Sprint> selectWhereGroupId(Long groupId) {
        return (root, query, cb) -> cb.equal(root.get("group").get("id"), groupId);
    }

    static Specification<Sprint> selectWhereName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    static Specification<Sprint> selectWhereStatus(EnumSprintStatus status) {
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    static Specification<Sprint> selectWherePriority(EnumSprintPriority priority) {
        return (root, query, cb) -> cb.equal(root.get("priority"), priority);
    }

    static Specification<Sprint> selectWhereStartDate(String startDate) {
        LocalDateTime dateTime = LocalDateTime.parse(startDate, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("startDate"), dateTime);
    }

    static Specification<Sprint> selectWhereDueDate(String dueDate) {
        LocalDateTime dateTime = LocalDateTime.parse(dueDate, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("dueDate"), dateTime);
    }
}
