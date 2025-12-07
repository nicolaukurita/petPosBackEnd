package br.com.etematica.pet.dto.request.promotionType;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public record PromotionTypeRequestDTO(
        @NotNull
        @JsonProperty("id")
        Integer id,
        @NotNull
        @JsonProperty("typeName")
        String typeName
) {
}
