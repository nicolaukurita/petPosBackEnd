package br.com.etematica.pet.model;

import lombok.*;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sale")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderModel {
    /**
     * Order Identification
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /**
     * Customer Id
     */
    private Integer customerId;
    /**
     * Order Date
     */
    private LocalDateTime date;
    /**
     * Order Status
     */
    private String orderStatus;
    /**
     * Total Amount
     */
    private BigDecimal totalAmount;
    /**
     * Payment Method
     */
    private String paymentMethod;
}
