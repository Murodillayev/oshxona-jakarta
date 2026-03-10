package uz.pdp.oshxona.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import uz.pdp.oshxona.config.JpaConfig;
import uz.pdp.oshxona.model.AuthUser;
import uz.pdp.oshxona.model.Client;
import uz.pdp.oshxona.repository.ClientRepository;

import java.util.Optional;

public class ClientRepositoryImpl implements ClientRepository {
    private static ClientRepositoryImpl instance;

    public static ClientRepositoryImpl getInstance() {
        if (instance == null) {
            instance = new ClientRepositoryImpl();
        }
        return instance;
    }

    public Optional<Client> findByChatId(String chatId) {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();
        try {
            TypedQuery<Client> query = entityManager.createQuery("""
                    FROM Client u 
                    WHERE not u.deleted and u.chatId = :chatId
                    """, Client.class);
            query.setParameter("chatId", chatId);
            Client client = query.getSingleResult();
            return Optional.of(client);

        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Client save(Client client) {
        EntityManager entityManager = JpaConfig.getEntityManagerFactory();

        entityManager.getTransaction().begin();
        if (findByChatId(client.getChatId()).isPresent()) {
            entityManager.merge(client);
        } else {
            entityManager.persist(client);
        }
        entityManager.getTransaction().commit();
        return client;
    }

}
