package ra.edu.service;

import ra.edu.model.Order;

import java.util.List;

public interface OrderService {

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    Order addOrder(Order order);

    Order updateOrder(Long id, Order order);

    void deleteOrder(Long id);
}