package br.com.petshop_api.service;

import br.com.petshop_api.dto.request.PetRequestDTO;
import br.com.petshop_api.dto.response.PetResponseDTO;
import br.com.petshop_api.model.Pet;
import br.com.petshop_api.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public PetResponseDTO cadastrar(PetRequestDTO dados) {
        Pet pet = new Pet();
        pet.setNome(dados.nome());
        pet.setEspecie(dados.especie());
        pet.setRaca(dados.raca());
        pet.setResponsavel(dados.responsavel());
        pet.setIdade(dados.idade());

        Pet petSalvo = petRepository.save(pet);

        return new PetResponseDTO(
                petSalvo.getId(),
                petSalvo.getNome(),
                petSalvo.getEspecie(),
                petSalvo.getRaca(),
                petSalvo.getResponsavel(),
                petSalvo.getIdade()
        );
    }

    public List<PetResponseDTO> listar() {
        return petRepository.findAll()
                .stream()
                .map(pet -> new PetResponseDTO(
                        pet.getId(),
                        pet.getNome(),
                        pet.getEspecie(),
                        pet.getRaca(),
                        pet.getResponsavel(),
                        pet.getIdade()
                ))
                .toList();
    }

    public PetResponseDTO buscarPorId(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado."));

        return new PetResponseDTO(
                pet.getId(),
                pet.getNome(),
                pet.getEspecie(),
                pet.getRaca(),
                pet.getResponsavel(),
                pet.getIdade()
        );
    }

    public PetResponseDTO atualizar(Long id, PetRequestDTO dados) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado."));

        pet.setNome(dados.nome());
        pet.setEspecie(dados.especie());
        pet.setRaca(dados.raca());
        pet.setResponsavel(dados.responsavel());
        pet.setIdade(dados.idade());

        Pet petAtualizado = petRepository.save(pet);

        return new PetResponseDTO(
                petAtualizado.getId(),
                petAtualizado.getNome(),
                petAtualizado.getEspecie(),
                petAtualizado.getRaca(),
                petAtualizado.getResponsavel(),
                petAtualizado.getIdade()
        );
    }

    public void deletar(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado."));

        petRepository.delete(pet);
    }
}
