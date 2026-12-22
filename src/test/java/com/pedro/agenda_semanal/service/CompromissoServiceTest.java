package com.pedro.agenda_semanal.service;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.model.Dia;
import com.pedro.agenda_semanal.repository.CompromissoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompromissoServiceTest {

    @Mock
    CompromissoRepository repository;

    @InjectMocks
    CompromissoService service;

    // os 3 testes vão aqui

    @Test
    void deveCriarCompromissoValido() {
        // PREPARAR
        Compromisso novo = new Compromisso(null, "Pedalar", Dia.QUARTA,
                LocalTime.of(17, 40), LocalTime.of(18, 40), Categoria.ATIVIDADE_FISICA);
        when(repository.save(novo)).thenReturn(novo);
        // findByDia não ensaiado: lista vazia, sem conflito

        // AGIR
        Compromisso criado = service.criar(novo);

        // VERIFICAR
        assertEquals("Pedalar", criado.getTitulo());
        verify(repository).save(novo);
    }

    @Test
    void deveRecusarFimAntesDoInicio() {
        // PREPARAR
        Compromisso invalido = new Compromisso(null, "Errado", Dia.SEGUNDA,
                LocalTime.of(10, 0), LocalTime.of(8, 0), Categoria.ESTUDOS);

        // AGIR + VERIFICAR
        assertThrows(IllegalArgumentException.class, () -> service.criar(invalido));

        // VERIFICAR: nada foi salvo
        verify(repository, never()).save(any());
    }

    @Test
    void deveRecusarConflito() {
        // PREPARAR
        Compromisso faculdade = new Compromisso(8L, "Faculdade", Dia.SEGUNDA,
                LocalTime.of(17, 45), LocalTime.of(18, 50), Categoria.ESTUDOS);

        Compromisso conflito = new Compromisso( null, "Conflito", Dia.SEGUNDA,
                LocalTime.of(18, 0), LocalTime.of(19, 0), Categoria.ESTUDOS);

        when(repository.findByDia(Dia.SEGUNDA)).thenReturn(List.of(faculdade));


        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> service.criar(conflito));
        assertTrue(erro.getMessage().contains("Faculdade"));

        verify(repository, never()).save(any());

    }

}