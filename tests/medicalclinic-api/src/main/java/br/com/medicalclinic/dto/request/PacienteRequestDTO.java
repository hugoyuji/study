package br.com.medicalclinic.dto.request;

import java.time.LocalDate;

public record PacienteRequestDTO(
        String nome,
        String cpf,
        LocalDate dataNascimento,
        String email,
        String telefone
) {
}