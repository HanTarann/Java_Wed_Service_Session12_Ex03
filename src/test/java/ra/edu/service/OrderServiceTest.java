package ra.edu.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ra.edu.model.Order;
import ra.edu.service.impl.OrderServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {

        orderService = new OrderServiceImpl();

        orderService.save(
                Order.builder()
                        .customerName("An")
                        .product("Laptop")
                        .quantity(1)
                        .totalAmount(1000.0)
                        .build()
        );
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> orders = orderService.findAll();

        assertFalse(orders.isEmpty());
    }

    @Test
    void getOrderById_Found() {

        Order order = orderService.findById(1L);

        assertEquals("An", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThrows(
                RuntimeException.class,
                () -> orderService.findById(99L)
        );
    }

    @Test
    void addOrder_Success() {

        Order order = Order.builder()
                .customerName("Binh")
                .product("Phone")
                .quantity(2)
                .totalAmount(500.0)
                .build();

        Order saved = orderService.save(order);

        assertNotNull(saved.getId());
    }

    @Test
    void updateOrder_Success() {

        Order update = Order.builder()
                .customerName("Updated")
                .product("Tablet")
                .quantity(3)
                .totalAmount(900.0)
                .build();

        Order result = orderService.update(1L, update);

        assertEquals("Updated", result.getCustomerName());
    }

    @Test
    void deleteOrder_RemovesElement() {

        orderService.delete(1L);

        assertEquals(0, orderService.findAll().size());
    }
}