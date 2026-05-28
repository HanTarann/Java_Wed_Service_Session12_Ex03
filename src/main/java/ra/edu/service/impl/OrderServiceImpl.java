package ra.edu.service;

import org.springframework.stereotype.Service;
import ra.edu.model.Order;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    private Long currentId = 1L;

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
                        new RuntimeException("Order not found")
                );
    }

    @Override
    public Order addOrder(Order order) {

        order.setId(currentId++);

        orders.add(order);

        return order;
    }

    @Override
    public Order updateOrder(Long id, Order updatedOrder) {

        Order oldOrder = getOrderById(id);

        oldOrder.setCustomerName(updatedOrder.getCustomerName());
        oldOrder.setProduct(updatedOrder.getProduct());
        oldOrder.setQuantity(updatedOrder.getQuantity());
        oldOrder.setTotalAmount(updatedOrder.getTotalAmount());

        return oldOrder;
    }

    @Override
    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        orders.remove(order);
    }
}