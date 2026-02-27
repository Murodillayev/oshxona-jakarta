package uz.pdp.oshxona.bot;

import uz.pdp.oshxona.service.AuthUserService;
import uz.pdp.oshxona.service.ClientService;

public class TelegramService {
    private final ClientService clientService = new ClientService();

    public void registerByChatId(String name, String chatId) {
        clientService.registerByChatId(name, chatId);

    }
}
