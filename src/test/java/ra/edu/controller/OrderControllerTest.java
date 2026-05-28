package ra.edu.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ra.edu.model.Order;
import ra.edu.service.OrderService;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private OrderService orderService;

    @Test
    void getAllOrders_ReturnList() throws Exception {

        List<Order> orders = Arrays.asList(
                new Order(1L, "An", "Laptop", 2, 2000.0),
                new Order(2L, "Bình", "Mouse", 1, 300.0)
        );

        Mockito.when(orderService.getAllOrders())
                .thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void getOrderById_Found() throws Exception {

        Order order = new Order(
                1L,
                "An",
                "Laptop",
                2,
                2000.0
        );

        Mockito.when(orderService.getOrderById(1L))
                .thenReturn(order);

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("An"));
    }

    @Test
    void getOrderById_NotFound() throws Exception {

        Mockito.when(orderService.getOrderById(anyLong()))
                .thenThrow(new RuntimeException("Order not found"));

        mockMvc.perform(get("/api/orders/100"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addOrder_Success() throws Exception {

        Order order = new Order(
                1L,
                "An",
                "Laptop",
                2,
                2000.0
        );

        Mockito.when(orderService.addOrder(any(Order.class)))
                .thenReturn(order);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void updateOrder_Success() throws Exception {

        Order order = new Order(
                1L,
                "An Updated",
                "Laptop",
                3,
                3000.0
        );

        Mockito.when(orderService.updateOrder(anyLong(), any(Order.class)))
                .thenReturn(order);

        mockMvc.perform(put("/api/orders/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerName").value("An Updated"));
    }

    @Test
    void deleteOrder_Success() throws Exception {

        Mockito.doNothing()
                .when(orderService)
                .deleteOrder(1L);

        mockMvc.perform(delete("/api/orders/1"))
                .andExpect(status().isNoContent());
    }
}