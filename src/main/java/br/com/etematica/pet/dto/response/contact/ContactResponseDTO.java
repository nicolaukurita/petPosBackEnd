package br.com.etematica.pet.dto.response.contact;

import lombok.Builder;

@Builder
public record ContactResponseDTO(
         Integer id,
         String name
) {
}
