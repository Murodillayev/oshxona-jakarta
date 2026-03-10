package uz.pdp.oshxona.repository;

import uz.pdp.oshxona.model.Client;

import java.util.Optional;

public interface ClientRepository {
    Optional<Client> findByChatId(String chatId);

    Client save(Client client);
}
