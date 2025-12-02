package br.com.etematica.pet.dto.request.order;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderRequestDTO(
        @NotNull
        Integer id,
        Integer customerId,
        @NotNull

        LocalDateTime date,

        String orderStatus,

        BigDecimal totalAmount,

        String paymentMethod
) {
}
