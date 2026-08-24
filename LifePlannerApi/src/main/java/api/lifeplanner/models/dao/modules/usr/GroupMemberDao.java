package api.lifeplanner.models.dao.modules.usr;

import api.lifeplanner.models.entities.modules.usr.GroupMember;
import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: GroupMember
 * Table: usr_group_members
 * Description: DAO for {@link GroupMember} rows in usr_group_members.
 */

@Repository
public interface GroupMemberDao extends JpaRepository<GroupMember, Long>, JpaSpecificationExecutor<GroupMember> {

    boolean existsByUserId(Long userId);

    boolean existsByGroupIdAndUserId(Long groupId, Long userId);

    Optional<GroupMember> findByUserId(Long userId);

    Optional<GroupMember> findByGroupIdAndUserId(Long groupId, Long userId);

    Optional<GroupMember> findByGroupIdAndRole(Long groupId, EnumGroupMemberRole role);

    List<GroupMember> findAllByGroupId(Long groupId);

    static Specification<GroupMember> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<GroupMember> selectWhereGroupId(Long groupId) {
        return (root, query, cb) -> cb.equal(root.get("group").get("id"), groupId);
    }
}
