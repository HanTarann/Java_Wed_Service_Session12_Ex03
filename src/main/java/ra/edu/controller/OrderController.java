package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.Order;
import ra.edu.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {

        return new ResponseEntity<>(
                orderService.getAllOrders(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(
            @PathVariable Long id
    ) {

        try {

            return new ResponseEntity<>(
                    orderService.getOrderById(id),
                    HttpStatus.OK
            );

        } catch (RuntimeException ex) {

            return new ResponseEntity<>(
                    ex.getMessage(),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @PostMapping
    public ResponseEntity<Order> addOrder(
            @RequestBody Order order
    ) {

        return new ResponseEntity<>(
                orderService.addOrder(order),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(
            @PathVariable Long id,
            @RequestBody Order order
    ) {

        try {

            return new ResponseEntity<>(
                    orderService.updateOrder(id, order),
                    HttpStatus.OK
            );

        } catch (RuntimeException ex) {

            return new ResponseEntity<>(
                    ex.getMessage(),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(
            @PathVariable Long id
    ) {

        try {

            orderService.deleteOrder(id);

            return new ResponseEntity<>(
                    HttpStatus.NO_CONTENT
            );

        } catch (RuntimeException ex) {

            return new ResponseEntity<>(
                    ex.getMessage(),
                    HttpStatus.NOT_FOUND
            );
        }
    }
}