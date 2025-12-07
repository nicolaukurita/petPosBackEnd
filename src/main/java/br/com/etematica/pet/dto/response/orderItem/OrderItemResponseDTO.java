package br.com.etematica.pet.dto.response.orderItem;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderItemResponseDTO(
        @NotNull
        @JsonProperty("id")
        Integer id,
        @NotNull
        @JsonProperty("orderId")
        Integer orderId,
        @NotNull
        @JsonProperty("productId")
        Integer productId,
        @NotNull
        @JsonProperty("quantity")
        Integer quantity,
        @NotNull
        @JsonProperty("unitPrice")
        BigDecimal unitPrice,
        @NotNull
        @JsonProperty("subtotal")
        BigDecimal subtotal
) {
}
