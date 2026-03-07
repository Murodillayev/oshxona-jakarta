package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;

public class MessageHandler {

    private final TelegramService telegramService = new TelegramService();

    public void handle(Message message) {

        String chatId = message.getChatId().toString();
        String text = message.getText();
        SendMessage sendMessage = new SendMessage(chatId, "");

        telegramService.registerByChatId(message.getFrom().getFirstName(), chatId);


        if (text.equals("/start")) {
            telegramService.sendWelcome(sendMessage);

        }else if (text.equals("Foods")) {
            telegramService.sendFoods(sendMessage);
        }

    }
}
