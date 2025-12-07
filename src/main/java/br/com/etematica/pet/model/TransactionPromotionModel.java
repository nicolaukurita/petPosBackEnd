package br.com.etematica.pet.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "transactionPromotion")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionPromotionModel {
    /**
     * Transaction Promotion ID (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /**
     * Transaction ID (Foreign Key)
     */
    private Integer orderId;
    /**
     * Promotion ID (Foreign Key)
     */
    private Integer promotionId;
    /**
     * Discount Applied
     */
    private BigDecimal discountApplied;
}
