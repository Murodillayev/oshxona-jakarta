package uz.pdp.oshxona.repository;

import uz.pdp.oshxona.model.Client;
import uz.pdp.oshxona.model.Order;
import uz.pdp.oshxona.model.enums.OrderStatus;

import java.util.List;

public interface OrderRepository {
    Order save(Order order);

    List<Order> getOrders(OrderStatus orderStatus, String chatId);
}
