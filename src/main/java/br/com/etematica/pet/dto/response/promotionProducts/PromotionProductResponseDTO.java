package br.com.etematica.pet.dto.response.promotionProducts;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record PromotionProductResponseDTO(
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
