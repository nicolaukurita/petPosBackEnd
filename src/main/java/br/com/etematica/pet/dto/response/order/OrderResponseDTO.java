package br.com.etematica.pet.dto.response.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record OrderResponseDTO(
        Integer id,
        Integer customerId,
        LocalDateTime date,
        String orderStatus,
        BigDecimal totalAmount,
        String paymentMethod
) {
}
