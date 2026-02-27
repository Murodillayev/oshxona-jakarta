package uz.pdp.oshxona.model.dto;


import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Set;

@Builder
@Getter
public class AuthUserDto {
    private String id;
    private String fullName;
    private String username;
    private String password;

    private List<String> errors;
}
