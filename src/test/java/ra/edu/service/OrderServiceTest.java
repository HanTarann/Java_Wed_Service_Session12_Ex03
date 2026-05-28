package ra.edu.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ra.edu.model.Order;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {

        orderService = new ra.edu.service.OrderServiceImpl();

        orderService.addOrder(
                Order.builder()
                        .customerName("An")
                        .product("Laptop")
                        .quantity(1)
                        .totalAmount(2000.0)
                        .build()
        );
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> orders = orderService.getAllOrders();

        assertFalse(orders.isEmpty());
    }

    @Test
    void getOrderById_Found() {

        Order order = orderService.getOrderById(1L);

        assertEquals("An", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThrows(
                RuntimeException.class,
                () -> orderService.getOrderById(99L)
        );
    }

    @Test
    void addOrder_Success() {

        Order order = Order.builder()
                .customerName("Bình")
                .product("Mouse")
                .quantity(2)
                .totalAmount(500.0)
                .build();

        Order saved = orderService.addOrder(order);

        assertNotNull(saved.getId());
    }

    @Test
    void updateOrder_Success() {

        Order update = Order.builder()
                .customerName("Updated")
                .product("Keyboard")
                .quantity(3)
                .totalAmount(1000.0)
                .build();

        Order result = orderService.updateOrder(1L, update);

        assertEquals("Updated", result.getCustomerName());
    }

    @Test
    void deleteOrder_RemovesElement() {

        orderService.deleteOrder(1L);

        assertEquals(
                0,
                orderService.getAllOrders().size()
        );
    }
}