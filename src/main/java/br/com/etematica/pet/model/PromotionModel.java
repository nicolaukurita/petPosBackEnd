package br.com.etematica.pet.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "promotion")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PromotionModel {
    /**
     * Promotion Id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /**
     * Name of promotion
     */
    private String name;
    /**
     * Description of promotion
     */
    private String description;
    /**
     * Start Date
     */
    private LocalDateTime startDate;
    /**
     * End Date
     */
    private LocalDateTime endDate;
    /**
     * Is Active
     */
    private Boolean isActive;
    /**
     * Foreign Key to PromotionTypes table
     */
    private Integer promotionTypeId;
    /**
     * e.g., a fixed amount or percentage
     */
    private Integer discountValue;
    /**
     * Requires Coupon
     */
    private Boolean requiresCoupon;
}
