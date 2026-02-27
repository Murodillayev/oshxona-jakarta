package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.meta.api.objects.Message;

public class MessageHandler {

    private final TelegramService telegramService = new TelegramService();
    public void handle(Message message) {

        String chatId = message.getChatId().toString();
        String text = message.getText();

        telegramService.registerByChatId(message.getFrom().getFirstName(), chatId);




    }
}
