package br.com.etematica.pet.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "promotionType")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PromotionTypeModel {
    /**
     * PromotionTypeID (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /**
     * Type Name
     */
    private String typeName;
}
