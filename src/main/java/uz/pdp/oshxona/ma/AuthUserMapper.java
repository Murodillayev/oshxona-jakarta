package uz.pdp.oshxona.ma;

import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.dto.AuthUserCreateDto;
import uz.pdp.oshxona.model.dto.AuthUserDto;

import java.time.LocalDateTime;

public class AuthUserMapper {
    private static AuthUserMapper instance;

    private AuthUserMapper() {
    }

    public static AuthUserMapper getInstance() {
        if (instance == null) {
            instance = new AuthUserMapper();
        }
        return instance;
    }

    public AuthUser fromDto(AuthUserCreateDto dto) {
        AuthUser authUser = new AuthUser();
        authUser.setFullName(dto.getFullName());
        authUser.setPassword(dto.getPassword());
        authUser.setUsername(dto.getUsername());
        authUser.setCreatedAt(LocalDateTime.now());
        authUser.setUpdatedAt(LocalDateTime.now());
//        authUser.setCreatedBy();
        return authUser;

    }

    public AuthUserDto toDto(AuthUser save) {
        return AuthUserDto.builder()
                .fullName(save.getFullName())
                .password(save.getPassword())
                .username(save.getUsername())
                .build();
    }
}
