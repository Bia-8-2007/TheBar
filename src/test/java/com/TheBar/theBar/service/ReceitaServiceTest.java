package com.TheBar.theBar.service;

import com.TheBar.theBar.data.ReceitaEntity;
import com.TheBar.theBar.data.ReceitaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class ReceitaServiceTest {

    private ReceitaRepository repository;
    private ReceitaService service;

    public ReceitaServiceTest() {
        // construtor vazio (pode até remover se quiser)
    }

    @BeforeEach
    void setup() {
        repository = Mockito.mock(ReceitaRepository.class);
        service = new ReceitaService(repository);
    }

    @Test
    void deveLancarErroSeNomeForVazio() {
        ReceitaEntity receita = new ReceitaEntity();
        receita.setNome(" ");
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> service.criar(receita));
        assertEquals("Nome obrigatório", exception.getMessage());
    }

    @Test
    void deveCriarReceitaValida() {
        ReceitaEntity receita = new ReceitaEntity();
        receita.setNome("Suco de Laranja");
        Mockito.when(repository.save(receita)).thenReturn(receita);

        ReceitaEntity resultado = service.criar(receita);

        assertNotNull(resultado);
        assertEquals("Suco de Laranja", resultado.getNome());
        Mockito.verify(repository).save(receita);
    }
}
