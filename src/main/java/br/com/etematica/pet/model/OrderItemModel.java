package br.com.etematica.pet.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "orderItem")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemModel {
    /**
     * Order Item Id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /**
     * Order Id
     */
    private Integer orderId;
    /**
     * Product Id
     */
    private Integer productId;
    /**
     * Quantity
     */
    private Integer quantity;
    /**
     * UnitPrice
     */
    @JsonProperty("price")
    private BigDecimal unitPrice;
    /**
     * Subtotal
     */
    private BigDecimal subtotal;
}
