package br.com.etematica.pet.dto.request.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    @JsonProperty("cart")
    private List<CartDTO> cartDTO;
    private BigDecimal totalAmount;
    private String PaymentMethod;
}
