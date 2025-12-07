package br.com.etematica.pet.dto.response.promotionType;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record PromotionTypeResponseDTO(
        @JsonProperty("id")
        Integer id,
        @JsonProperty("typeName")
        String typeName
) {
}
