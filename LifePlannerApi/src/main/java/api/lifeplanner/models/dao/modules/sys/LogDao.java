package api.lifeplanner.models.dao.modules.sys;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.sys.Log;
import api.lifeplanner.models.enums.modules.sys.EnumHttpMethod;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Log
 * Table: sys_logs
 * Description: DAO for {@link Log} rows in sys_logs, with optional {@link Specification} filters.
 */

@Repository
public interface LogDao extends JpaRepository<Log, Long>, JpaSpecificationExecutor<Log> {

    SpecDateAxis<Log> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    static Specification<Log> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<Log> selectWhereEndpoint(String endpoint) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("endpoint")), "%" + endpoint.toLowerCase() + "%");
    }

    static Specification<Log> selectWhereHttpMethod(String method) {
        EnumHttpMethod httpMethod = EnumHttpMethod.valueOf(method.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("httpMethod"), httpMethod);
    }

    static Specification<Log> selectWhereStatusCode(Integer statusCode) {
        return (root, query, cb) -> cb.equal(root.get("statusCode"), statusCode);
    }

    static Specification<Log> selectWhereStatus(String status) {
        return (root, query, cb) -> cb.equal(cb.lower(root.get("status")), status.toLowerCase());
    }

    static Specification<Log> selectWhereDurationMs(Integer durationMs) {
        return (root, query, cb) -> cb.equal(root.get("durationMs"), durationMs.longValue());
    }

    static Specification<Log> selectWhereRelatedId(Long relatedId) {
        return (root, query, cb) -> cb.equal(root.get("relatedId"), relatedId);
    }

    static Specification<Log> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<Log> selectWhereIpAddress(String ipAddress) {
        return (root, query, cb) -> cb.equal(root.get("ipAddress"), ipAddress);
    }

    static Specification<Log> selectWhereErrorCode(String errorCode) {
        return (root, query, cb) -> cb.equal(root.get("errorCode"), errorCode);
    }
}
