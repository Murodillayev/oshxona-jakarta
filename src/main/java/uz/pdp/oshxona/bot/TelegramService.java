package uz.pdp.oshxona.bot;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import uz.pdp.oshxona.model.Client;
import uz.pdp.oshxona.model.Order;
import uz.pdp.oshxona.model.dto.FoodDto;
import uz.pdp.oshxona.repository.ClientRepository;
import uz.pdp.oshxona.repository.impl.ClientRepositoryImpl;
import uz.pdp.oshxona.service.ClientService;
import uz.pdp.oshxona.service.FoodService;
import uz.pdp.oshxona.service.OrderService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TelegramService {
    private final ClientRepository clientRepository = ClientRepositoryImpl.getInstance();
    private final OrderService orderService = new OrderService();
    private final FoodService foodService = new FoodService();

    public void registerByChatId(String name, String chatId) {
        Client client = clientRepository.findByChatId(chatId).orElse(null);
        if (client == null) {
            Client newClient = new Client();
            newClient.setName(name);
            newClient.setChatId(chatId);
            newClient.setCreatedAt(LocalDateTime.now());
            newClient.setUpdatedAt(LocalDateTime.now());
            newClient.setDeleted(false);
            clientRepository.save(newClient);
        }

    }

    public void sendWelcome(SendMessage sendMessage) {
        sendMessage.setText("Assalomu alaykum");
        mainMenu(sendMessage);
        sendMess(sendMessage);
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

        if (foods.isEmpty()) {
            sendMessage.setText("Menu bo'sh");
        } else {
            sendMessage.setText("========= Menu ===========");
            foodsButtons(sendMessage, foods);
        }


        sendMess(sendMessage);

    }

    private void foodsButtons(SendMessage sendMessage, List<FoodDto> foods) {
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        for (FoodDto food : foods) {
            InlineKeyboardButton foodButton = new InlineKeyboardButton();
            foodButton.setText(food.getName());
            foodButton.setCallbackData("food:" + food.getId()); //

            List<InlineKeyboardButton> row = new ArrayList<>();
            row.add(foodButton);
            rows.add(row);
        }

        inlineKeyboardMarkup.setKeyboard(rows);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);

    }

    private void sendMess(SendMessage sendMessage) {
        OshxonaBot.getInstance().sendMessage(sendMessage);
    }

    public void addFoodToCart(String data, String chatId) {
        String foodId = data.split(":")[1];
        orderService.addCart(foodId, chatId);
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Savatga qoshildi");
    }

    public void sendFoodInfo(String data, String chatId) {
        String foodId = data.replace("food:", "");
        SendMessage sendMessage = new SendMessage(chatId, "");
        try {
            FoodDto food = foodService.get(foodId);
            StringBuilder foodInfo = new StringBuilder();
            foodInfo.append(food.getName())
                    .append("\n")
                    .append(food.getPrice()).append(" so'm")
                    .append("\n")
                    .append(food.getDescription())
                    .append("\n")
                    .append("Qoldiq: ").append(food.getTotalAmount()).append(" ta");

            sendMessage.setText(foodInfo.toString());


            foodButton(sendMessage, food);
        } catch (Exception e) {
            sendMessage.setText("Food with id " + foodId + " not found");

        }


        sendMess(sendMessage);
    }

    private void foodButton(SendMessage sendMessage, FoodDto food) {
        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        InlineKeyboardButton addCartButton = new InlineKeyboardButton();
        addCartButton.setText("Savatga qoshish");
        addCartButton.setCallbackData("add_cart:" + food.getId()); //

        List<InlineKeyboardButton> row = new ArrayList<>();
        row.add(addCartButton);
        rows.add(row);

        inlineKeyboardMarkup.setKeyboard(rows);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
    }


}
