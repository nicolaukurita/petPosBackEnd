package br.com.etematica.pet.dto.request.promotionProducts;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public record PromotionProductRequestDTO(
        @NotNull
        @JsonProperty("id")
        Integer id,
        @JsonProperty("promotionId")
        Integer promotionId,
        @JsonProperty("productId")
        Integer productId,
        @JsonProperty("quantity")
        Integer quantity
) {
}
