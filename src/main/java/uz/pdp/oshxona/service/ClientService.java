package uz.pdp.oshxona.service;

import uz.pdp.oshxona.model.Client;
import uz.pdp.oshxona.repository.ClientRepository;

public class ClientService {

    private final ClientRepository repository = new ClientRepository();

    public void registerByChatId(String name, String chatId) {

        // FIND BY CHAT ID


//      if exist  return;


        // IF USER IS NULL
        Client client = new Client();
        client.setChatId(chatId);
        client.setName(name);

        // REPOSITORY SAVE


    }
}
