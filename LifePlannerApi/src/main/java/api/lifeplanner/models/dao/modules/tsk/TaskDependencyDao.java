package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.tsk.TaskDependency;
import api.lifeplanner.models.enums.modules.tsk.EnumTaskDependencyType;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Table: tsk_task_dependencies
 * Description: DAO for {@link TaskDependency} rows in tsk_task_dependencies.
 */

@Repository
public interface TaskDependencyDao extends JpaRepository<TaskDependency, Long>, JpaSpecificationExecutor<TaskDependency> {

    SpecDateAxis<TaskDependency> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    boolean existsByOriginTask_IdAndTargetTask_IdAndType(Long originTaskId, Long targetTaskId, EnumTaskDependencyType type);

    boolean existsByTargetTask_IdAndType(Long targetTaskId, EnumTaskDependencyType type);

    Optional<TaskDependency> findByTargetTask_IdAndType(Long targetTaskId, EnumTaskDependencyType type);

    List<TaskDependency> findByOriginTask_IdAndType(Long originTaskId, EnumTaskDependencyType type);

    List<TaskDependency> findAllByTargetTask_IdAndType(Long targetTaskId, EnumTaskDependencyType type);

    @Query("SELECT td FROM TaskDependency td JOIN FETCH td.originTask JOIN FETCH td.targetTask WHERE td.originTask.id IN :taskIds OR td.targetTask.id IN :taskIds ORDER BY td.id ASC")
    List<TaskDependency> findAllByOriginTask_IdInOrTargetTask_IdIn(@Param("taskIds") Collection<Long> taskIds);

    @Modifying
    @Query("DELETE FROM TaskDependency td WHERE td.originTask.id = :taskId OR td.targetTask.id = :taskId")
    void deleteAllByOriginTask_IdOrTargetTask_Id(@Param("taskId") Long taskId);

    static Specification<TaskDependency> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<TaskDependency> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<TaskDependency> selectWhereOriginTaskId(Long originTaskId) {
        return (root, query, cb) -> cb.equal(root.get("originTask").get("id"), originTaskId);
    }

    static Specification<TaskDependency> selectWhereTargetTaskId(Long targetTaskId) {
        return (root, query, cb) -> cb.equal(root.get("targetTask").get("id"), targetTaskId);
    }

    static Specification<TaskDependency> selectWhereType(EnumTaskDependencyType type) {
        return (root, query, cb) -> cb.equal(root.get("type"), type);
    }

    static Specification<Task> selectWhereChildOfTaskId(Long childOfTaskId) {
        return (root, query, cb) -> {
            var subquery = query.subquery(Long.class);
            var dependency = subquery.from(TaskDependency.class);
            subquery.select(dependency.get("targetTask").get("id"));
            subquery.where(
                cb.equal(dependency.get("originTask").get("id"), childOfTaskId),
                cb.equal(dependency.get("type"), EnumTaskDependencyType.CHILDREN)
            );
            return root.get("id").in(subquery);
        };
    }
}
