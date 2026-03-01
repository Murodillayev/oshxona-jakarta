package uz.pdp.oshxona.validator;


import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.dto.AuthUserCreateDto;
import uz.pdp.oshxona.model.dto.AuthUserDto;
import uz.pdp.oshxona.model.dto.AuthUserUpdateDto;
import uz.pdp.oshxona.repository.AuthUserRepository;
import uz.pdp.oshxona.repository.impl.AuthUserRepositoryImpl;
import uz.pdp.oshxona.utils.ErrorConstants;

import java.util.*;

public class AuthUserValidator {

    private final AuthUserRepository repository = AuthUserRepositoryImpl.getInstance();

    private static AuthUserValidator instance;

    private AuthUserValidator() {

    }

    public static AuthUserValidator getInstance() {
        if (instance == null) {
            instance = new AuthUserValidator();
        }
        return instance;
    }

    public AuthUser existsAndGet(String id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException(ErrorConstants.USER_NOT_FOUND)
        );
    }

    public List<String> onCreate(AuthUserCreateDto dto) {

        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

        Set<ConstraintViolation<AuthUserCreateDto>> errors = validator.validate(dto);

        if (!errors.isEmpty()) {
            List<String> errorMessages = new ArrayList<>();

            for (ConstraintViolation<AuthUserCreateDto> error : errors) {
                errorMessages.add(error.getMessage());
            }
            return errorMessages;
        }

        return Collections.emptyList();

    }

    public List<String> onUpdate(AuthUserUpdateDto dto) {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        Set<ConstraintViolation<AuthUserUpdateDto>> errors = validator.validate(dto);
        if (!errors.isEmpty()) {
            List<String> errorMessages = new ArrayList<>();
            for (ConstraintViolation<AuthUserUpdateDto> error : errors) {
                errorMessages.add(error.getMessage());
            }
            return errorMessages;
        }

        return Collections.emptyList();
    }


}
