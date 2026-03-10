package uz.pdp.oshxona.service;


import uz.pdp.oshxona.mapper.FoodMapper;
import uz.pdp.oshxona.model.Food;
import uz.pdp.oshxona.model.dto.FoodDto;
import uz.pdp.oshxona.repository.FoodRepository;
import uz.pdp.oshxona.repository.impl.FoodRepositoryImpl;

import java.util.List;

public class FoodService {
    private final FoodMapper mapper = FoodMapper.getInstance();

    private final FoodRepository repository = FoodRepositoryImpl.getInstance();

    public List<FoodDto> getAll() {
        List<Food> foods = repository.findAll();
        return mapper.toDto(foods);
    }

    public FoodDto get(String foodId) {
        Food food = repository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food with id " + foodId + " not found"));
        return mapper.toDto(food);
    }
}
