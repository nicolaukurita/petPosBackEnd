package br.com.etematica.pet.dto.request.transactionPromotion;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransactionPromotionRequestDTO(
        @NotNull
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
