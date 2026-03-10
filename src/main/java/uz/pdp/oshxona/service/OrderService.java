package uz.pdp.oshxona.service;

import uz.pdp.oshxona.mapper.FoodMapper;
import uz.pdp.oshxona.model.Client;
import uz.pdp.oshxona.model.Food;
import uz.pdp.oshxona.model.Order;
import uz.pdp.oshxona.model.dto.OrderCartDto;
import uz.pdp.oshxona.model.enums.OrderStatus;
import uz.pdp.oshxona.repository.ClientRepository;
import uz.pdp.oshxona.repository.FoodRepository;
import uz.pdp.oshxona.repository.OrderRepository;
import uz.pdp.oshxona.repository.impl.ClientRepositoryImpl;
import uz.pdp.oshxona.repository.impl.FoodRepositoryImpl;
import uz.pdp.oshxona.repository.impl.OrderRepositoryImpl;

import java.util.List;

public class OrderService {
    private final FoodRepository foodRepository = FoodRepositoryImpl.getInstance();
    private final FoodMapper foodMapper = FoodMapper.getInstance();
    private final OrderRepository orderRepository = OrderRepositoryImpl.getInstance();
    private final ClientRepository clientRepository = ClientRepositoryImpl.getInstance();

    public void addCart(String foodId, String chatId) {
        Food food = foodRepository.findById(foodId).orElse(null);
        Client client = clientRepository.findByChatId(chatId).orElse(null);
        if (food == null || client == null) {
            return;
        }
        Order order = new Order();
        order.setClient(client);
        order.setFood(food);
        order.setAmount(1);
        order.setStatus(OrderStatus.IN_CART);
        orderRepository.save(order);
    }

    public List<OrderCartDto> getCart(String chatId) {
        List<Order> orders = orderRepository.getOrders(OrderStatus.IN_CART, chatId);
        return orders.stream().map(
                o -> {
                    return OrderCartDto.builder()
                            .id(o.getId())
                            .quantity(o.getAmount())
                            .food(foodMapper.toDto(o.getFood()))
                            .build();
                }
        ).toList();

    }
}
