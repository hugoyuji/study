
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
}
