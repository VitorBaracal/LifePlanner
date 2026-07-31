package api.lifeplanner.models.dao.modules.tsk;

import api.lifeplanner.models.entities.modules.tsk.TaskTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskTag
 * Table: tsk_task_tags
 * Description: DAO for {@link TaskTag} rows in tsk_task_tags.
 */

@Repository
public interface TaskTagDao extends JpaRepository<TaskTag, Long> {

    boolean existsByTask_IdAndTag_Id(Long taskId, Long tagId);

    @Query("SELECT tt FROM TaskTag tt JOIN FETCH tt.tag JOIN FETCH tt.task WHERE tt.task.id IN :taskIds ORDER BY tt.task.id ASC, tt.tag.id ASC")
    List<TaskTag> findAllByTask_IdInFetchTag(@Param("taskIds") Collection<Long> taskIds);

    void deleteByTask_Id(Long taskId);
}
