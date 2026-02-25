package uz.pdp.oshxona.service;


import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import uz.pdp.oshxona.ma.AuthUserMapper;
import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.dto.AuthUserCreateDto;
import uz.pdp.oshxona.model.dto.AuthUserDto;
import uz.pdp.oshxona.repository.AuthUserRepository;
import uz.pdp.oshxona.repository.impl.AuthUserRepositoryImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AuthUserService {
    AuthUserMapper mapper = AuthUserMapper.getInstance();
    AuthUserRepository repository = AuthUserRepositoryImpl.getInstance();

    private static AuthUserService authUserService;

    public static AuthUserService getInstance() {
        if (authUserService == null) {
            authUserService = new AuthUserService();
        }
        return authUserService;
    }

    private AuthUserService() {
    }

    public AuthUser login(String username, String password) {
        return null;
    }

    public AuthUserDto create(AuthUserCreateDto dto) {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<AuthUserCreateDto>> errors = validator.validate(dto);
        if (!errors.isEmpty()) {
            List<String> errorMessages = new ArrayList<>();

            for (ConstraintViolation<AuthUserCreateDto> error : errors) {
                errorMessages.add(error.getMessage());
            }
            return AuthUserDto.builder()
                    .errors(errorMessages)
                    .build();
        }

        AuthUser authUser = mapper.fromDto(dto);

        return mapper.toDto(repository.save(authUser));

    }
}
