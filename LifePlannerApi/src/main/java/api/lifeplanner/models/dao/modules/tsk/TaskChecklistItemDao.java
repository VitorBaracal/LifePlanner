package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklistItem;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Table: tsk_task_checklist_items
 * Description: DAO for {@link TaskChecklistItem} rows in tsk_task_checklist_items.
 */

@Repository
public interface TaskChecklistItemDao extends JpaRepository<TaskChecklistItem, Long>, JpaSpecificationExecutor<TaskChecklistItem> {

    SpecDateAxis<TaskChecklistItem> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<TaskChecklistItem> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    List<TaskChecklistItem> findAllByChecklist_IdOrderByPositionAscIdAsc(Long checklistId);

    List<TaskChecklistItem> findAllByChecklist_IdInOrderByChecklist_IdAscPositionAscIdAsc(Collection<Long> checklistIds);

    @Query("SELECT COALESCE(MAX(i.position), -1) FROM TaskChecklistItem i WHERE i.checklist.id = :checklistId")
    Integer findMaxPositionByChecklistId(@Param("checklistId") Long checklistId);

    void deleteByChecklist_Id(Long checklistId);

    static Specification<TaskChecklistItem> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<TaskChecklistItem> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<TaskChecklistItem> selectWhereChecklistId(Long checklistId) {
        return (root, query, cb) -> cb.equal(root.get("checklist").get("id"), checklistId);
    }

    static Specification<TaskChecklistItem> selectWhereTitle(String title) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
    }

    static Specification<TaskChecklistItem> selectWhereChecked(Boolean checked) {
        return (root, query, cb) -> cb.equal(root.get("checked"), checked);
    }
}
