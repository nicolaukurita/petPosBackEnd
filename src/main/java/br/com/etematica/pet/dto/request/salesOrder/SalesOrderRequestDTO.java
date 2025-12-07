package br.com.etematica.pet.dto.request.salesOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SalesOrderRequestDTO(
        @NotNull
        @JsonProperty("id")
        Integer id,
        @JsonProperty("customerId")
        Integer customerId,
        @NotNull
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
