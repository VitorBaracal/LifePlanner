package api.lifeplanner.services.usr.user.webServicePutUser.handler;

import api.lifeplanner.services.usr.user.webServicePutUser.structures.RequestPutUser;
import api.lifeplanner.services.usr.user.webServicePutUser.structures.ResponsePutUser;

import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumUserPlan;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.models.exceptions.types.FailureException;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.utils.shared.PasswordCrypto;
import api.lifeplanner.models.utils.shared.SystemUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 09/02/2026
 * Author: Vitor Guimar├úes TI
 * Module: Usr
 * Entity: User
 * Description: Event handler for PUT User (Usr) endpoint. Loads the User, applies updates and optional password hashing via {@link UserDao}, throws OperationException or FailureException on business rule violations.
 */

@Service
public class HandlerPutUser {

    private final UserDao userDao;

    public HandlerPutUser(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional
    public ResponsePutUser execute(RequestPutUser request) {

        User user = userDao.findById(request.getId())
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));

        if (request.getName() != null) {
            user.setName(request.getName());
        }

        if (request.getUsername() != null) {
            if (userDao.existsByUsernameAndIdNot(request.getUsername(), request.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00003);
            }
            user.setUsername(request.getUsername());
        }

        if (request.getCpf() != null) {

            String cpf = SystemUtils.onlyDigits(request.getCpf());

            if (cpf.length() != 11) {
                throw new FailureException(EnumMessageFailure.FEX00051);
            }
            if (!SystemUtils.validateCpf(cpf)) {
                throw new FailureException(EnumMessageFailure.FEX00052);
            }
            if (userDao.existsByCpfAndIdNot(cpf, request.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00005);
            }
            user.setCpf(cpf);
        }

        if (request.getCnpj() != null) {

            String cnpj = SystemUtils.onlyDigits(request.getCnpj());

            if (cnpj.length() != 14) {
                throw new FailureException(EnumMessageFailure.FEX00053);
            }

            if (!SystemUtils.validateCnpj(cnpj)) {
                throw new FailureException(EnumMessageFailure.FEX00054);
            }

            if (userDao.existsByCnpjAndIdNot(cnpj, request.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00006);
            }
            user.setCnpj(cnpj);
        }

        if (request.getEmail() != null) {
            if (userDao.existsByEmailAndIdNot(request.getEmail(), request.getId())) {
                throw new OperationException(EnumMessageOperation.OEX00002);
            }
            user.setEmail(request.getEmail());
        }

        if (request.getPassword() != null) {
            if (!SystemUtils.validatePassword(request.getPassword())) {
                throw new FailureException(EnumMessageFailure.FEX00050);
            }
            user.setPassword(PasswordCrypto.encodePassword(request.getPassword()));
        }

        if (request.getStatus() != null) {
            user.setStatus(EnumUserStatus.valueOf(request.getStatus()));
        }

        if (request.getRole() != null) {
            user.setRole(EnumUserRole.valueOf(request.getRole()));
        }

        if (request.getPlan() != null) {
            user.setPlan(EnumUserPlan.valueOf(request.getPlan()));
        }

        userDao.save(user);
        return new ResponsePutUser(user);
    }
}
