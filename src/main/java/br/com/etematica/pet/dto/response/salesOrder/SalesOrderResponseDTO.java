package br.com.etematica.pet.dto.response.salesOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record SalesOrderResponseDTO(
        @JsonProperty("id")
        Integer id,
        @JsonProperty("customerId")
        Integer customerId,
        @JsonProperty("date")
        LocalDateTime date,
        @JsonProperty("orderStatus")
        String orderStatus,
        @JsonProperty("totalAmount")
        BigDecimal totalAmount,
        @JsonProperty("paymentMethod")
        String paymentMethod
) {
}
