package br.com.medicalclinic.service;

import br.com.medicalclinic.dto.request.PacienteRequestDTO;
import br.com.medicalclinic.dto.response.PacienteResponseDTO;
import br.com.medicalclinic.model.Paciente;
import br.com.medicalclinic.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public PacienteResponseDTO cadastrar(PacienteRequestDTO dados) {
        Paciente paciente = new Paciente();
        paciente.setNome(dados.nome());
        paciente.setCpf(dados.cpf());
        paciente.setDataNascimento(dados.dataNascimento());
        paciente.setEmail(dados.email());
        paciente.setTelefone(dados.telefone());

        repository.save(paciente);

        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                paciente.getCpf(),
                paciente.getDataNascimento(),
                paciente.getEmail(),
                paciente.getTelefone()
        );
    }

    public List<PacienteResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(p -> new PacienteResponseDTO(
                        p.getId(),
                        p.getNome(),
                        p.getCpf(),
                        p.getDataNascimento(),
                        p.getEmail(),
                        p.getTelefone()
                ))
                .toList();
    }

    public PacienteResponseDTO buscarPorId(Long id) {
        Paciente paciente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                paciente.getCpf(),
                paciente.getDataNascimento(),
                paciente.getEmail(),
                paciente.getTelefone()
        );
    }

    public PacienteResponseDTO atualizar(Long id, PacienteRequestDTO dados) {
        Paciente paciente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        paciente.setNome(dados.nome());
        paciente.setCpf(dados.cpf());
        paciente.setDataNascimento(dados.dataNascimento());
        paciente.setEmail(dados.email());
        paciente.setTelefone(dados.telefone());

        paciente = repository.save(paciente);

        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                paciente.getCpf(),
                paciente.getDataNascimento(),
                paciente.getEmail(),
                paciente.getTelefone()
        );
    }

    public void excluir(Long id) {
        Paciente paciente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        repository.delete(paciente);
    }
}