package br.com.petshop_api.controller;

import br.com.petshop_api.dto.request.PetRequestDTO;
import br.com.petshop_api.dto.response.PetResponseDTO;
import br.com.petshop_api.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
}