package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import uz.pdp.oshxona.model.dto.FoodDto;
import uz.pdp.oshxona.service.ClientService;
import uz.pdp.oshxona.service.FoodService;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class TelegramService {
    private final ClientService clientService = new ClientService();
    private final FoodService foodService = new FoodService();
    OshxonaBot bot = new OshxonaBot();

    public void registerByChatId(String name, String chatId) {
        clientService.registerByChatId(name, chatId);

    }

    public void sendWelcome(SendMessage sendMessage) {
        sendMessage.setText("Assalomu alaykum");
        mainMenu(sendMessage);
    }

    public void mainMenu(SendMessage sendMessage) {
        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup();
        KeyboardRow row1 = new KeyboardRow();

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("Foods");

        KeyboardButton button2 = new KeyboardButton();
        button2.setText("My Orders");

        KeyboardRow row2 = new KeyboardRow();

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("Cart 🛒");

        row1.add(button1);
        row1.add(button2);
        row2.add(button3);

        keyboard.setKeyboard(List.of(row1, row2));
        sendMessage.setReplyMarkup(keyboard);

    }

    public void sendFoods(SendMessage sendMessage) {
        List<FoodDto> foods = foodService.getAll();
        sendMessage.setText("========= Menu ===========");

        foodsButtons(sendMessage, foods);

        bot.sendMessage(sendMessage);


    }

    private void foodsButtons(SendMessage sendMessage, List<FoodDto> foods) {
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowsInline = new ArrayList<>();
        List<InlineKeyboardButton> rowInline = new ArrayList<>();

        for (FoodDto food : foods) {
            InlineKeyboardButton foodButton = new InlineKeyboardButton();
            foodButton.setText(food.getName());
            foodButton.setCallbackData("food:" + food.getId()); //
            rowInline.add(foodButton);
        }

        rowsInline.add(rowInline);
        inlineKeyboardMarkup.setKeyboard(rowsInline);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);

    }


}
