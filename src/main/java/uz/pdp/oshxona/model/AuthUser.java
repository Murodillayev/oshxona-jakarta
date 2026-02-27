package uz.pdp.oshxona.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import uz.pdp.oshxona.model.base.BaseEntity;

@Entity
@Getter
@Setter
@Table(name = "auth_user")
public class AuthUser extends BaseEntity {

    @Column(name = "full_name")
    private String fullName;


    @Column(unique = true, nullable = false)
    private String username;


    private String password;
}
