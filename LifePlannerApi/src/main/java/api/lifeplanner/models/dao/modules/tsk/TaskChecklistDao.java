package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.TaskChecklist;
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
 * Entity: TaskChecklist
 * Table: tsk_task_checklists
 * Description: DAO for {@link TaskChecklist} rows in tsk_task_checklists.
 */

@Repository
public interface TaskChecklistDao extends JpaRepository<TaskChecklist, Long>, JpaSpecificationExecutor<TaskChecklist> {

    SpecDateAxis<TaskChecklist> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<TaskChecklist> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    List<TaskChecklist> findAllByTask_IdOrderByPositionAscIdAsc(Long taskId);

    List<TaskChecklist> findAllByTask_IdInOrderByTask_IdAscPositionAscIdAsc(Collection<Long> taskIds);

    @Query("SELECT COALESCE(MAX(c.position), -1) FROM TaskChecklist c WHERE c.task.id = :taskId")
    Integer findMaxPositionByTaskId(@Param("taskId") Long taskId);

    void deleteByTask_Id(Long taskId);

    static Specification<TaskChecklist> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<TaskChecklist> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<TaskChecklist> selectWhereTaskId(Long taskId) {
        return (root, query, cb) -> cb.equal(root.get("task").get("id"), taskId);
    }

    static Specification<TaskChecklist> selectWhereName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }
}
