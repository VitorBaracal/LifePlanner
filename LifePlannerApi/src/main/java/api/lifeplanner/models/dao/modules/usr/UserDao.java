package api.lifeplanner.models.dao.modules.usr;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import api.lifeplanner.models.entities.modules.usr.User;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Table: sys_users
 * Description: DAO for {@link User} rows in sys_users, with Spring Data derived methods and optional {@link Specification} filters.
 */

@Repository
public interface UserDao extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    SpecDateAxis<User> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<User> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    boolean existsByUsername(String username);

    boolean existsByCpf(String cpf);

    boolean existsByCnpj(String cnpj);

    boolean existsByEmail(String email);

    boolean existsByApiKeyAndStatus(String apiKey, EnumUserStatus status);

    Optional<User> findByApiKeyAndStatus(String apiKey, EnumUserStatus status);

    Optional<User> findByEmailIgnoreCaseAndStatus(String email, EnumUserStatus status);

    boolean existsByUsernameAndIdNot(String username, Long id);

    boolean existsByCpfAndIdNot(String cpf, Long id);

    boolean existsByCnpjAndIdNot(String cnpj, Long id);

    boolean existsByEmailAndIdNot(String email, Long id);

    static Specification<User> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<User> selectWhereName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    static Specification<User> selectWhereUserName(String username) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("username")), "%" + username.toLowerCase() + "%");
    }

    static Specification<User> selectWhereCpf(String cpf) {
        return (root, query, cb) -> cb.equal(root.get("cpf"), cpf);
    }

    static Specification<User> selectWhereCnpj(String cnpj) {
        return (root, query, cb) -> cb.equal(root.get("cnpj"), cnpj);
    }

    static Specification<User> selectWhereEmail(String email) {
        return (root, query, cb) -> cb.equal(cb.lower(root.get("email")), email.toLowerCase());
    }

    static Specification<User> selectWhereStatus(String status) {
        return (root, query, cb) -> cb.equal(cb.lower(root.get("status")), status.toLowerCase());
    }

    static Specification<User> selectWhereRole(String role) {
        return (root, query, cb) -> cb.equal(cb.lower(root.get("role")), role.toLowerCase());
    }

    static Specification<User> selectWherePlan(String plan) {
        return (root, query, cb) -> cb.equal(cb.lower(root.get("plan")), plan.toLowerCase());
    }
}
