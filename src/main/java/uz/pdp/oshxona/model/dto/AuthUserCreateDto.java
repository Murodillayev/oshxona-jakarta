package uz.pdp.oshxona.model.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AuthUserCreateDto {
    private String fullName;

    @NotNull
    @NotBlank
    @Size(min = 3, max = 10, message = "3 va 10 oraligida bolsin")
    private String username;

    private String password;
}
