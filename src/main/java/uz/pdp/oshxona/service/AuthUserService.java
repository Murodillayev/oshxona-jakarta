package uz.pdp.oshxona.service;


import jakarta.servlet.http.HttpServletRequest;
import uz.pdp.oshxona.mapper.AuthUserMapper;
import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.dto.AuthUserCreateDto;
import uz.pdp.oshxona.model.dto.AuthUserDto;
import uz.pdp.oshxona.model.dto.AuthUserUpdateDto;
import uz.pdp.oshxona.repository.AuthUserRepository;
import uz.pdp.oshxona.repository.impl.AuthUserRepositoryImpl;
import uz.pdp.oshxona.utils.ErrorConstants;
import uz.pdp.oshxona.validator.AuthUserValidator;

import java.util.List;

public class AuthUserService {
    private AuthUserMapper mapper = AuthUserMapper.getInstance();
    private AuthUserValidator validator = AuthUserValidator.getInstance();
    private AuthUserRepository repository = AuthUserRepositoryImpl.getInstance();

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

        AuthUser authUser = repository.findByUsername(username).orElseThrow(
                () -> new RuntimeException(ErrorConstants.BAD_CREDENTIALS)
        );
        if (!authUser.getPassword().equals(password)) {
            throw new RuntimeException(ErrorConstants.BAD_CREDENTIALS);
        }
        return authUser;
    }

    public AuthUserDto create(AuthUserCreateDto dto, HttpServletRequest req) {
        String sessionId = req.getSession().getAttribute("userId").toString();

        List<String> errorMessages = validator.onCreate(dto);

        if (!errorMessages.isEmpty()) {
            return AuthUserDto.builder()
                    .errors(errorMessages)
                    .build();
        }

        AuthUser authUser = mapper.fromDto(dto);

        authUser.setCreatedBy(sessionId);
        AuthUser save = repository.save(authUser);
        return mapper.toDto(save);

    }

    // post createdto, put updatedto, get dto

    public AuthUserDto update(AuthUserUpdateDto dto, String id) {
        List<String> errorMessages = validator.onUpdate(dto);
        if (!errorMessages.isEmpty()) {
            return AuthUserDto.builder()
                    .errors(errorMessages)
                    .build();
        }
        AuthUser authUser = validator.existsAndGet(id);

        mapper.fromDto(dto, authUser);
        AuthUser save = repository.save(authUser);
        return mapper.toDto(save);
    }

    public AuthUserDto get(String id) {
        AuthUser authUser = validator.existsAndGet(id);
        return mapper.toDto(authUser);
    }

    public List<AuthUserDto> getAll() {
        List<AuthUser> users = repository.findAll();
        return mapper.toDto(users);
    }

    public void delete(String id) {
        AuthUser authUser = validator.existsAndGet(id);
        authUser.setDeleted(true);
        repository.save(authUser);
    }

    public void registerByChatId(String chatId) {
        AuthUser authUser = repository.findByChatId(chatId).orElse(null);

    }
}


// create   {name,phone,email,age,username, password}
// update  {name,phone,email,age,username, password}, id
// get  {name,phone,email,age,username, password}


// ui -> servlet -> service(business logic) -> repository (dao) -> db

// ui -> servlet -> service(business logic), mapper, validator -> repository (dao) -> db