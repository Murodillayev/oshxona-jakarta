package uz.pdp.oshxona.model.dto;

import lombok.Builder;

@Builder
public class OrderCartDto {
    private String id;
    private FoodDto food;
    private Integer quantity;
}
