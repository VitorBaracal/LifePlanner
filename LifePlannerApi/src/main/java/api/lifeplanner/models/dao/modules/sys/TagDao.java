package api.lifeplanner.models.dao.modules.sys;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.sys.Tag;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Table: sys_tags
 * Description: DAO for {@link Tag} rows in sys_tags, with optional {@link Specification} filters and Spring Data query methods.
 */

@Repository
public interface TagDao extends JpaRepository<Tag, Long>, JpaSpecificationExecutor<Tag> {

    SpecDateAxis<Tag> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<Tag> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    boolean existsByUserIdAndNameIgnoreCaseAndModuleIsNull(Long userId, String name);

    boolean existsByUserIdAndNameIgnoreCaseAndModuleId(Long userId, String name, Long moduleId);

    boolean existsByUserIdAndNameIgnoreCaseAndModuleIsNullAndIdNot(Long userId, String name, Long id);

    boolean existsByUserIdAndNameIgnoreCaseAndModuleIdAndIdNot(Long userId, String name, Long moduleId, Long id);

    static Specification<Tag> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<Tag> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<Tag> selectWhereModuleId(Long moduleId) {
        return (root, query, cb) -> cb.equal(root.get("module").get("id"), moduleId);
    }

    static Specification<Tag> selectWhereName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    static Specification<Tag> selectWhereColor(String color) {
        return (root, query, cb) -> cb.equal(root.get("color"), color);
    }
}
