package br.com.petshop_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record PetRequestDTO(

        @NotBlank
        String nome,

        @NotBlank
        String especie,

        String raca,

        @NotBlank
        String responsavel,

        @NotNull
        @PositiveOrZero
        Integer idade
) {
}