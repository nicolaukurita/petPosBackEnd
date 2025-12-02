package br.com.etematica.pet.model;

import lombok.*;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="product")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String code;
    private String gtin;
    private String description;
    private Integer ncm;
    private BigDecimal buyPrice;
    private BigDecimal sellPrice;
}
