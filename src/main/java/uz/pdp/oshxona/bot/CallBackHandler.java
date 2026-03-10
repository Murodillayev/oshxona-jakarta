package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.meta.api.objects.CallbackQuery;

public class CallBackHandler {
    private final TelegramService telegramService = new TelegramService();

    public void handle(CallbackQuery callbackQuery) {

        String data = callbackQuery.getData();
        String chatId = callbackQuery.getMessage().getChatId().toString();

        if (data.startsWith("food:")) {
            telegramService.sendFoodInfo(data, chatId);
        }
        if (data.startsWith("add_cart:")) {
            telegramService.addFoodToCart(data, chatId);
        }

    }
}
