package br.com.medicalclinic.repository;

import br.com.medicalclinic.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}