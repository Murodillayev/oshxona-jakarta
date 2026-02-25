package uz.pdp.oshxona.repository.impl;

import jakarta.persistence.EntityManager;
import uz.pdp.oshxona.config.JpaConfig;
import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.repository.AuthUserRepository;

import java.util.List;
import java.util.Optional;


public class AuthUserRepositoryImpl implements AuthUserRepository {

    private static AuthUserRepositoryImpl instance;

    private AuthUserRepositoryImpl() {
    }

    public static AuthUserRepositoryImpl getInstance() {
        if (instance == null) {
            instance = new AuthUserRepositoryImpl();
        }
        return instance;
    }

    @Override
    public AuthUser save(AuthUser authUser) {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();

        entityManager.getTransaction().begin();
        if (findById(authUser.getId()).isPresent()) {
            entityManager.merge(authUser);
        } else {
            entityManager.persist(authUser);
        }
        entityManager.getTransaction().commit();
        return authUser;
    }

    @Override
    public Optional<AuthUser> findById(String id) {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();
        try {
            AuthUser authUser = entityManager.find(AuthUser.class, id);
            return Optional.of(authUser);

        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<AuthUser> findAll() {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();

        return entityManager.createQuery("select u from AuthUser u", AuthUser.class).getResultList();

    }
}
