package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class OshxonaBot extends TelegramLongPollingBot {
    private static OshxonaBot instance;

    private final MessageHandler messageHandler = new MessageHandler();
    private final CallBackHandler callBackHandler = new CallBackHandler();

    public OshxonaBot() {
        super("7757092297:AAEX_f1aACceuXFbg0ORcnLlWE5zGnFJ_UA");
    }

    public static OshxonaBot getInstance() {
        if (instance == null) {
            instance = new OshxonaBot();
        }
        return instance;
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
        return "pdp_matket_bot";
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
