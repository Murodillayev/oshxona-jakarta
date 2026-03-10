package uz.pdp.oshxona.model.dto;

import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Builder
public class FoodDto {
    private String id;
    private String name;
    private String description;

    private Integer price;

    private String image;

    private Integer totalAmount;
}
