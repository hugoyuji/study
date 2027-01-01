package br.com.medicalclinic.controller;

import br.com.medicalclinic.dto.request.PacienteRequestDTO;
import br.com.medicalclinic.dto.response.PacienteResponseDTO;
import br.com.medicalclinic.service.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PacienteResponseDTO cadastrar(@RequestBody PacienteRequestDTO dados) {
        return service.cadastrar(dados);
    }

    @GetMapping
    public List<PacienteResponseDTO> listarTodos() {
        return service.listarTodos();
    }
}