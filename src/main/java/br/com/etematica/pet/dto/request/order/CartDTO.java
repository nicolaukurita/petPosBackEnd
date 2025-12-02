package br.com.etematica.pet.dto.request.order;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class CartDTO {
    private Integer id;
    private String gtin;
    private String description;
    private BigDecimal sellPrice;
    private Integer quantity;
    private BigDecimal totalAmount;
}
