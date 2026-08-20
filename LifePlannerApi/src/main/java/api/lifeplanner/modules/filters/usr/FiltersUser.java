package api.lifeplanner.modules.filters.usr;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.user.get.structures.RequestGetUser;
import api.lifeplanner.shared.utils.shared.SystemUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Builds JPA {@link Specification} filters for GET User from {@link RequestGetUser}.
 */

@Component
public class FiltersUser {

    public Specification<User> build(RequestGetUser request) {

        Specification<User> spec = (root, query, cb) -> cb.conjunction();

        spec = SpecBuilder.applyAny(spec, request.getId(), UserDao::selectWhereId);
        spec = SpecBuilder.applyAny(spec, request.getName(), UserDao::selectWhereName);
        spec = SpecBuilder.applyAny(spec, request.getUsername(), UserDao::selectWhereUserName);
        spec = SpecBuilder.applyAny(spec, request.getCpf(), cpf -> UserDao.selectWhereCpf(SystemUtils.onlyDigits(cpf)));
        spec = SpecBuilder.applyAny(spec, request.getCnpj(), cnpj -> UserDao.selectWhereCnpj(SystemUtils.onlyDigits(cnpj)));
        spec = SpecBuilder.applyAny(spec, request.getEmail(), UserDao::selectWhereEmail);
        spec = SpecBuilder.applyAny(spec, request.getStatus(), UserDao::selectWhereStatus);
        spec = SpecBuilder.applyAny(spec, request.getRole(), UserDao::selectWhereRole);
        spec = SpecBuilder.applyAny(spec, request.getPlan(), UserDao::selectWherePlan);
        spec = SpecBuilder.applyCreatedDateFilters(spec, request, UserDao.CREATED_DATE_AXIS);
        spec = SpecBuilder.applyUpdatedDateFilters(spec, request, UserDao.UPDATED_DATE_AXIS);

        return spec;
    }
}
