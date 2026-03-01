package uz.pdp.oshxona.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthUserUpdateDto {

    private String fullName;

    @NotNull
    @NotBlank
    @Size(min = 3, max = 10, message = "3 va 10 oraligida bolsin")
    private String username;
}
