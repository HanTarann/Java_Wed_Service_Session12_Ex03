package ra.edu.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Order {

    private Long id;

    private String customerName;

    private String product;

    private Integer quantity;

    private Double totalAmount;
}