package br.com.etematica.pet.dto.request.promotion;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record PromotionRequestDTO(
        @NotNull
        @JsonProperty("id")
        Integer id,
        @NotNull
        @JsonProperty("name")
        String name,
        @JsonProperty("description")
        String description,
        @JsonProperty("startDate")
        LocalDateTime startDate,
        @JsonProperty("endDate")
        LocalDateTime endDate,
        @JsonProperty("isActive")
        Boolean isActive,
        @JsonProperty("promotionTypeId")
        Integer promotionTypeId,
        @JsonProperty("discountValue")
        Integer discountValue,
        @JsonProperty("requiresCoupon")
        Boolean requiresCoupon
) {
}
