package br.com.etematica.pet.dto.response.product;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {
    private Integer id;
    private String gtin;
    private String description;
    private BigDecimal buyPrice;
    private BigDecimal sellPrice;
}
