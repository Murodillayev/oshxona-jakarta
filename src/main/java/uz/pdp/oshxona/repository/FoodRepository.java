package uz.pdp.oshxona.repository;

import uz.pdp.oshxona.model.Food;

import java.util.List;
import java.util.Optional;

public interface FoodRepository {
    Optional<Food> findById(String foodId);

    List<Food> findAll();
}
