package uz.pdp.oshxona.mapper;

import uz.pdp.oshxona.model.Food;
import uz.pdp.oshxona.model.dto.FoodDto;

import java.util.List;
import java.util.stream.Collectors;

public class FoodMapper {
    private static FoodMapper instance;

    public static FoodMapper getInstance() {
        if (instance == null) {
            instance = new FoodMapper();
        }
        return instance;
    }

    public FoodDto toDto(Food food) {
        return FoodDto.builder()
                .id(food.getId())
                .name(food.getName())
                .price(food.getPrice())
                .image(food.getImage())
                .totalAmount(food.getTotalAmount())
                .description(food.getDescription())
                .build();
    }

    public List<FoodDto> toDto(List<Food> foods) {
        return foods.stream().map(this::toDto).collect(Collectors.toList());
    }
}
