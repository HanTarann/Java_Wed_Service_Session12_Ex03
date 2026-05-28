package ra.edu.service.impl;

import org.springframework.stereotype.Service;
import ra.edu.model.Order;
import ra.edu.service.OrderService;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }

    @Override
    public Order getOrderById(Long id) {

        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    @Override
    public Order addOrder(Order order) {

        order.setId((long) (orders.size() + 1));

        orders.add(order);

        return order;
    }

    @Override
    public Order updateOrder(Long id, Order order) {

        Order oldOrder = getOrderById(id);

        oldOrder.setCustomerName(order.getCustomerName());
        oldOrder.setProduct(order.getProduct());
        oldOrder.setQuantity(order.getQuantity());
        oldOrder.setTotalAmount(order.getTotalAmount());

        return oldOrder;
    }

    @Override
    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        orders.remove(order);
    }
}