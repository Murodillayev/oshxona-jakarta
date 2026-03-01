package uz.pdp.oshxona.mapper;

import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.dto.AuthUserCreateDto;
import uz.pdp.oshxona.model.dto.AuthUserDto;
import uz.pdp.oshxona.model.dto.AuthUserUpdateDto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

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
        return authUser;

    }

    public void fromDto(AuthUserUpdateDto dto, AuthUser authUser) {
        authUser.setFullName(dto.getFullName());
        authUser.setUsername(dto.getUsername());
        authUser.setUpdatedAt(LocalDateTime.now());
    }


    public AuthUserDto toDto(AuthUser save) {
        return AuthUserDto.builder()
                .id(save.getId())
                .fullName(save.getFullName())
                .password(save.getPassword())
                .username(save.getUsername())
                .build();
    }

    public List<AuthUserDto> toDto(List<AuthUser> users) {
        return users.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
