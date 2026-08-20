package api.lifeplanner.modules.services.usr.user;

import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.usr.user.post.structures.RequestPostUser;
import api.lifeplanner.modules.endpoints.usr.user.post.structures.ResponsePostUser;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.exceptions.types.FailureException;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.shared.PasswordCrypto;
import api.lifeplanner.shared.utils.shared.SystemUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: User
 * Description: Business service that creates a user with uniqueness checks and password hashing.
 */

@Service
public class ServiceCreateUser {

    private final UserDao userDao;

    public ServiceCreateUser(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional
    public ResponsePostUser execute(RequestPostUser request) {

        User user = new User();

        user.setName(request.getName());

        if (userDao.existsByUsername(request.getUsername())) {
            throw new OperationException(EnumMessageOperation.OEX00003);
        }
        user.setUsername(request.getUsername());

        if (request.getCpf() != null) {

            String cpf = SystemUtils.onlyDigits(request.getCpf());

            if (cpf.length() != 11) {
                throw new FailureException(EnumMessageFailure.FEX00051);
            }
            if (!SystemUtils.validateCpf(cpf)) {
                throw new FailureException(EnumMessageFailure.FEX00052);
            }
            if (userDao.existsByCpf(cpf)) {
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

            if (userDao.existsByCnpj(cnpj)) {
                throw new OperationException(EnumMessageOperation.OEX00006);
            }
            user.setCnpj(cnpj);
        }

        if (userDao.existsByEmail(request.getEmail())) {
            throw new OperationException(EnumMessageOperation.OEX00002);
        }
        user.setEmail(request.getEmail());

        if (!SystemUtils.validatePassword(request.getPassword())) {
            throw new FailureException(EnumMessageFailure.FEX00050);
        }
        user.setPassword(PasswordCrypto.encodePassword(request.getPassword()));

        user.setApiKey(UUID.randomUUID().toString());
        userDao.save(user);

        return new ResponsePostUser(user);
    }
}
