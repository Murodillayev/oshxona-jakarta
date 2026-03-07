package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class OshxonaBot extends TelegramLongPollingBot {

    private final MessageHandler messageHandler = new MessageHandler();
    private final CallBackHandler callBackHandler = new CallBackHandler();

    public OshxonaBot() {
        super("8476604088:AAFDGcE4L20dm7rnBZLBlYsQvtYKuli2M-Q");
    }

    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage()) {
            messageHandler.handle(update.getMessage());

        } else if (update.hasCallbackQuery()) {
            callBackHandler.handle(update.getCallbackQuery());
        }

    }

    @Override
    public String getBotUsername() {
        return "onlayntaklifbot";
    }


    public void sendMessage(SendMessage message) {
        message.enableHtml(true);
        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
