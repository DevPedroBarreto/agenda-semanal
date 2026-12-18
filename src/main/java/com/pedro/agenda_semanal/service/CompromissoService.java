package com.pedro.agenda_semanal.service;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.model.Dia;
import com.pedro.agenda_semanal.repository.CompromissoRepository;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;


@Service // "esta classe é um service; Spring, crie e gerencie"
public class CompromissoService {

    private final CompromissoRepository repository;

    public CompromissoService(CompromissoRepository repository) {   // injeção de dependência, como no controller
        this.repository = repository;
    }

    private void validarHorario(Compromisso c) {
        if (!c.getFim().isAfter(c.getInicio())) {
            throw new IllegalArgumentException("O fim precisa ser depois do início");
        }
    }

    private void validarConflito(Compromisso novo, Long idIgnorado) {
        for (Compromisso existente : repository.findByDia(novo.getDia())) {

            if (existente.getId().equals(idIgnorado)) {
                continue;                   // pula este e vai para o próximo
            }
            if (novo.getInicio().isBefore(existente.getFim())
                    && existente.getInicio().isBefore(novo.getFim())) {
                throw new IllegalArgumentException(
                        "Conflito de horário com: " + existente.getTitulo());
            }
        }
    }

    public List<Compromisso> listar(Dia dia, Categoria categoria) {
        List<Compromisso> compromissos;

        if (dia != null && categoria != null) {
            compromissos = repository.findByDiaAndCategoria(dia, categoria);
        } else if (dia != null) {
            compromissos = repository.findByDia(dia);
        } else if (categoria != null) {
            compromissos = repository.findByCategoria(categoria);
        } else {
            compromissos = repository.findAll();
        }

        compromissos.sort(Comparator.comparing(Compromisso::getDia).thenComparing(Compromisso::getInicio)); // ordena os dados

        return compromissos; // retorna os dados ordenados pelo sort()
    }

    public Optional<Compromisso> buscar(Long id) {
        return repository.findById(id);
    }

    public Compromisso criar(Compromisso novo) {
        validarHorario(novo);
        validarConflito(novo, null);

        return repository.save(novo);
    }

    public boolean deletar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    public Optional<Compromisso> atualizar(Long id, Compromisso dados) {
        validarHorario(dados);
        validarConflito(dados, id);

        if (!repository.existsById(id)) {
            return Optional.empty();
        }

        dados.setId(id);
        return Optional.of(repository.save(dados));
    }

    public Map<Categoria, Double> resumoHoras() {
        Map<Categoria, Double> total = new EnumMap<>(Categoria.class);

        for (Categoria cat : Categoria.values()) {          // todas começam em zero
            total.put(cat, 0.0);
        }

        for (Compromisso c : repository.findAll()) {        // soma cada compromisso da categoria
            long minutos = Duration.between(c.getInicio(), c.getFim()).toMinutes();
            total.merge(c.getCategoria(), minutos / 60.0, Double::sum);
        }

        return total;
    }

}