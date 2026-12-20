
package br.com.petshop_api.service;

import br.com.petshop_api.dto.request.PetRequestDTO;
import br.com.petshop_api.dto.response.PetResponseDTO;
import br.com.petshop_api.model.Pet;
import br.com.petshop_api.repository.PetRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

    @Mock
    private PetRepository petRepository;

    @InjectMocks
    private PetService petService;

    @Test
    void deveCadastrarPet() {
        PetRequestDTO dados = new PetRequestDTO(
                "Rex",
                "Cachorro",
                "Labrador",
                "João",
                3
        );

        when(petRepository.save(any(Pet.class)))
                .thenAnswer(invocation -> {
                    Pet pet = invocation.getArgument(0);
                    pet.setId(1L);
                    return pet;
                });

        PetResponseDTO resposta = petService.cadastrar(dados);

        assertNotNull(resposta);
        assertEquals(1L, resposta.getId());
        assertEquals("Rex", resposta.getNome());
        assertEquals("Cachorro", resposta.getEspecie());

        verify(petRepository, times(1)).save(any(Pet.class));
    }

    @Test
    void deveListarPets() {
        Pet pet1 = new Pet();
        pet1.setId(1L);
        pet1.setNome("Rex");
        pet1.setEspecie("Cachorro");
        pet1.setRaca("Labrador");
        pet1.setResponsavel("João");
        pet1.setIdade(3);

        Pet pet2 = new Pet();
        pet2.setId(2L);
        pet2.setNome("Mimi");
        pet2.setEspecie("Gato");
        pet2.setRaca("Siamês");
        pet2.setResponsavel("Maria");
        pet2.setIdade(2);

        when(petRepository.findAll()).thenReturn(List.of(pet1, pet2));

        List<PetResponseDTO> resposta = petService.listar();

        assertNotNull(resposta);
        assertEquals(2, resposta.size());

        assertEquals("Rex", resposta.get(0).getNome());
        assertEquals("Mimi", resposta.get(1).getNome());

        verify(petRepository, times(1)).findAll();
    }

    @Test
    void deveBuscarPetPorId() {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setNome("Rex");
        pet.setEspecie("Cachorro");
        pet.setRaca("Labrador");
        pet.setResponsavel("João");
        pet.setIdade(3);

        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));

        PetResponseDTO resposta = petService.buscarPorId(1L);

        assertNotNull(resposta);
        assertEquals(1L, resposta.getId());
        assertEquals("Rex", resposta.getNome());
        assertEquals("Cachorro", resposta.getEspecie());

        verify(petRepository, times(1)).findById(1L);
    }


    @Test
    void deveLancarExcecaoQuandoPetNaoEncontrado() {
        when(petRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException excecao = assertThrows(
                RuntimeException.class,
                () -> petService.buscarPorId(99L)
        );

        assertEquals("Pet não encontrado.", excecao.getMessage());

        verify(petRepository, times(1)).findById(99L);
    }

    @Test
    void deveAtualizarPet() {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setNome("Rex");
        pet.setEspecie("Cachorro");
        pet.setRaca("Labrador");
        pet.setResponsavel("João");
        pet.setIdade(3);

        PetRequestDTO dados = new PetRequestDTO(
                "Thor",
                "Cachorro",
                "Golden Retriever",
                "Maria",
                5
        );

        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));
        when(petRepository.save(any(Pet.class))).thenAnswer(invocation -> invocation.getArgument(0));

        PetResponseDTO resposta = petService.atualizar(1L, dados);

        assertNotNull(resposta);
        assertEquals(1L, resposta.getId());
        assertEquals("Thor", resposta.getNome());
        assertEquals("Golden Retriever", resposta.getRaca());
        assertEquals("Maria", resposta.getResponsavel());
        assertEquals(5, resposta.getIdade());

        verify(petRepository, times(1)).findById(1L);
        verify(petRepository, times(1)).save(any(Pet.class));
    }

    @Test
    void deveLancarExcecaoAoAtualizarPetNaoEncontrado() {
        PetRequestDTO dados = new PetRequestDTO(
                "Thor",
                "Cachorro",
                "Golden Retriever",
                "Maria",
                5
        );

        when(petRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException excecao = assertThrows(
                RuntimeException.class,
                () -> petService.atualizar(99L, dados)
        );

        assertEquals("Pet não encontrado.", excecao.getMessage());

        verify(petRepository, times(1)).findById(99L);
        verify(petRepository, never()).save(any(Pet.class));
    }

    @Test
    void deveDeletarPet() {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setNome("Rex");
        pet.setEspecie("Cachorro");
        pet.setRaca("Labrador");
        pet.setResponsavel("João");
        pet.setIdade(3);

        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));

        petService.deletar(1L);

        verify(petRepository, times(1)).findById(1L);
        verify(petRepository, times(1)).delete(pet);
    }

    @Test
    void deveLancarExcecaoAoDeletarPetNaoEncontrado() {
        when(petRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException excecao = assertThrows(
                RuntimeException.class,
                () -> petService.deletar(99L)
        );

        assertEquals("Pet não encontrado.", excecao.getMessage());

        verify(petRepository, times(1)).findById(99L);
        verify(petRepository, never()).delete(any(Pet.class));
    }
}
