package br.com.petshop_api.controller;

import br.com.petshop_api.dto.request.PetRequestDTO;
import br.com.petshop_api.dto.response.PetResponseDTO;
import br.com.petshop_api.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public ResponseEntity<PetResponseDTO> cadastrar(@RequestBody PetRequestDTO dados) {
        PetResponseDTO pet = petService.cadastrar(dados);

        return ResponseEntity.status(201).body(pet);
    }

    @GetMapping
    public ResponseEntity<List<PetResponseDTO>> listar() {
        List<PetResponseDTO> pets = petService.listar();

        return ResponseEntity.ok(pets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetResponseDTO> buscarPorId(@PathVariable Long id) {
        PetResponseDTO pet = petService.buscarPorId(id);

        return ResponseEntity.ok(pet);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody PetRequestDTO dados) {

        PetResponseDTO pet = petService.atualizar(id, dados);

        return ResponseEntity.ok(pet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        petService.deletar(id);

        return ResponseEntity.noContent().build();
    }
}