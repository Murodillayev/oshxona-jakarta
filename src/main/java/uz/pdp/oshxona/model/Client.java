package uz.pdp.oshxona.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import uz.pdp.oshxona.model.base.BaseEntity;

@Getter
@Setter
@Entity
public class Client extends BaseEntity {
    private String name;

    private String phone;

    @Column(name = "chat_id", unique = true)
    private String chatId;
}


