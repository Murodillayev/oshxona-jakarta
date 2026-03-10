package uz.pdp.oshxona.repository.impl;

import uz.pdp.oshxona.model.Order;
import uz.pdp.oshxona.model.enums.OrderStatus;
import uz.pdp.oshxona.repository.OrderRepository;

import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {
    private static OrderRepositoryImpl instance;

    public static OrderRepositoryImpl getInstance() {
        if (instance == null) {
            instance = new OrderRepositoryImpl();
        }
        return instance;
    }

    @Override
    public Order save(Order order) {
        return null;
    }

    @Override
    public List<Order> getOrders(OrderStatus orderStatus, String chatId) {


        return List.of();
    }
}
