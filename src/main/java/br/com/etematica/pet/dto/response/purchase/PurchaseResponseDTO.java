package br.com.etematica.pet.dto.response.purchase;

import lombok.Builder;

@Builder
public record PurchaseResponseDTO(
         Integer id,
         String cnpj
) {
}
