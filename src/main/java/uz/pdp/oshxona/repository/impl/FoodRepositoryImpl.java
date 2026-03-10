package uz.pdp.oshxona.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import uz.pdp.oshxona.config.JpaConfig;
import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.Food;
import uz.pdp.oshxona.model.dto.FoodDto;
import uz.pdp.oshxona.repository.FoodRepository;

import java.util.List;
import java.util.Optional;

public class FoodRepositoryImpl implements FoodRepository {
    private static FoodRepositoryImpl instance;

    public static FoodRepository getInstance() {
        if (instance == null) {
            instance = new FoodRepositoryImpl();
        }
        return instance;
    }

    @Override
    public Optional<Food> findById(String foodId) {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();
        try {
            TypedQuery<Food> query = entityManager.createQuery("""
                    FROM Food u 
                    WHERE not u.deleted and u.id = :id
                    """, Food.class);
            query.setParameter("id", foodId);
            Food food = query.getSingleResult();
            return Optional.of(food);

        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Food> findAll() {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();
        return entityManager.createQuery("select u from Food u where u.deleted = false", Food.class).getResultList();
    }
}
