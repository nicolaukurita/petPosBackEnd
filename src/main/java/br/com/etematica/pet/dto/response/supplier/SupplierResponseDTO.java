package br.com.etematica.pet.dto.response.supplier;

import lombok.Builder;

@Builder
public record SupplierResponseDTO(
         Integer id,
         String name
) {
}
