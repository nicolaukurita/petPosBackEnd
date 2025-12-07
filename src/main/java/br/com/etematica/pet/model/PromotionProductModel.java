package br.com.etematica.pet.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "promotionProducts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PromotionProductModel {
    /**
     * PromotionProductID (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /**
     * Promotion Id - Foreign Key
     */
    private Integer promotionId;
    /**
     * Product Id - Foreign Key
     */
    private Integer productId;
    /**
     * Quantity
     */
    private Integer quantity;
}
