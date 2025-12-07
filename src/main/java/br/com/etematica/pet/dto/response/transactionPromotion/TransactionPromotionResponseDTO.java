package br.com.etematica.pet.dto.response.transactionPromotion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record TransactionPromotionResponseDTO(
        @JsonProperty("id")
        Integer id,
        @JsonProperty("orderId")
        Integer orderId,
        @JsonProperty("promotionId")
        Integer promotionId,
        @JsonProperty("discountApplied")
        BigDecimal discountApplied
) {
}
