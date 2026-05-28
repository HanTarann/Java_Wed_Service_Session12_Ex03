package ra.edu.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ra.edu.model.Order;
import ra.edu.service.OrderService;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllOrders() throws Exception {

        List<Order> orders = List.of(
                Order.builder()
                        .id(1L)
                        .customerName("An")
                        .product("Laptop")
                        .quantity(1)
                        .totalAmount(2000.0)
                        .build()
        );

        when(orderService.getAllOrders())
                .thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void testGetOrderById_Found() throws Exception {

        Order order = Order.builder()
                .id(1L)
                .customerName("An")
                .product("Laptop")
                .quantity(1)
                .totalAmount(2000.0)
                .build();

        when(orderService.getOrderById(1L))
                .thenReturn(order);

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetOrderById_NotFound() throws Exception {

        when(orderService.getOrderById(99L))
                .thenThrow(new RuntimeException("Not found"));

        mockMvc.perform(get("/api/orders/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testAddOrder() throws Exception {

        Order order = Order.builder()
                .id(1L)
                .customerName("An")
                .product("Laptop")
                .quantity(1)
                .totalAmount(2000.0)
                .build();

        when(orderService.addOrder(org.mockito.ArgumentMatchers.any(Order.class)))
                .thenReturn(order);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}