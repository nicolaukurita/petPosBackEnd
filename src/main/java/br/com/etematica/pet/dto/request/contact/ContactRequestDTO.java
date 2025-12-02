package br.com.etematica.pet.dto.request.contact;

import jakarta.validation.constraints.NotNull;

public record ContactRequestDTO(
         Integer id,
        @NotNull
         String name
) {
}
