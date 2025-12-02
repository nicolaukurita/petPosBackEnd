package br.com.etematica.pet.dto.request.product;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequestDTO(
        Integer id,
        String code,
        @NotNull
        String gtin,
        @NotNull
        String description,
        Integer ncm,
        BigDecimal buyPrice,
        BigDecimal sellPrice
) {
}
