package br.com.etematica.pet.dto.response.promotion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record PromotionResponseDTO(
        @JsonProperty("id")
        Integer id,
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
