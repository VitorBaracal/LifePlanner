package api.lifeplanner.models.dao.modules.usr;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.usr.Group;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: Group
 * Table: sys_groups
 * Description: DAO for {@link Group} rows in sys_groups.
 */

@Repository
public interface GroupDao extends JpaRepository<Group, Long>, JpaSpecificationExecutor<Group> {

    SpecDateAxis<Group> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<Group> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);

    static Specification<Group> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<Group> selectWhereName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    static Specification<Group> selectWhereStatus(String status) {
        return (root, query, cb) -> cb.equal(root.get("status"), EnumUserStatus.valueOf(status));
    }
}
