package uz.pdp.oshxona.service;


import uz.pdp.oshxona.model.dto.FoodDto;

import java.util.List;

public class FoodService {
    public List<FoodDto> getAll() {
        return List.of(new FoodDto("1","Osh"), new FoodDto("2","Manti"));
    }
}
