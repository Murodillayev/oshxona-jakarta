package uz.pdp.oshxona.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import uz.pdp.oshxona.model.base.BaseEntity;

@Entity
@Getter
@Setter
public class Food extends BaseEntity {
    private String name;

    private String code;

    @Column(columnDefinition = "varchar(1000)")
    private String description;

    private Integer price;

    private String image;

    @Column(columnDefinition = "boolean default true")
    private Boolean active = true;

    @Column(name = "total_amount")
    private Integer totalAmount = 0;
}
