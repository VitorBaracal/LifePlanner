package api.lifeplanner.services.usr.user.webServiceGetUser.handler;

import api.lifeplanner.services.usr.user.webServiceGetUser.structures.RequestGetUser;
import api.lifeplanner.services.usr.user.webServiceGetUser.structures.ResponseGetUser;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.utils.shared.SystemUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

/**
 * Created at: 06/03/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for GET User (Usr) endpoint. Uses {@link UserDao} with {@link SpecBuilder} and specifications for optional filters.
 */

@Service
public class HandlerGetUser {

    private final UserDao userDao;

    public HandlerGetUser(UserDao userDao) {
        this.userDao = userDao;
    }

    public Page<ResponseGetUser> execute(RequestGetUser request) {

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

        return SpecBuilder.findAll(userDao, spec, request.getPagination(), Sort.by("id").ascending()).map(ResponseGetUser::new);
    }
}
