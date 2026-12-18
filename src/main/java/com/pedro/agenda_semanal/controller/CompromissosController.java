package com.pedro.agenda_semanal.controller;


import com.pedro.agenda_semanal.dto.CompromissoRequest;
import com.pedro.agenda_semanal.dto.CompromissoResponse;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.service.CompromissoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Dia;
import java.util.Map;


@RestController
public class CompromissosController {

    private final CompromissoService service;

    public CompromissosController(CompromissoService service) {
        this.service = service;
    }


    @GetMapping("/compromissos")
    public List<CompromissoResponse> listar(@RequestParam(required = false) Dia dia, @RequestParam(required = false)Categoria categoria) {

        return service.listar(dia, categoria).stream()
                .map(CompromissoResponse::de)
                .toList();
    }


    @PostMapping("/compromissos")
    public ResponseEntity<CompromissoResponse> criar(@Valid @RequestBody CompromissoRequest req) {
        try {
            Compromisso criado = service.criar(req.paraEntidade()); // ENTRADA: Request → entity
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(CompromissoResponse.de(criado)); // SAÍDA: entity → Response
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/compromissos/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (service.deletar(id)) {
            return ResponseEntity.noContent().build();    // 204: apagou, nada para devolver
        }
        return ResponseEntity.notFound().build();         // 404: não existia
    }


    @GetMapping("/compromissos/{id}")
    public ResponseEntity<CompromissoResponse> buscar(@PathVariable Long id) {

        Optional<Compromisso> c = service.buscar(id);
        if (c.isPresent()) {
            return ResponseEntity.ok(CompromissoResponse.de(c.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/compromissos/{id}")
    public ResponseEntity<CompromissoResponse> atualizar(@PathVariable Long id, @Valid @RequestBody CompromissoRequest req) {
        try {
            Optional<Compromisso> atualizado = service.atualizar(id, req.paraEntidade());
            if (atualizado.isPresent()) {

                return ResponseEntity.ok(CompromissoResponse.de(atualizado.get())); // 200
            }
            return ResponseEntity.notFound().build();             // 404
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();           // 400
        }
    }

    @GetMapping("/compromissos/resumo")
    public Map<Categoria, Double> resumo() {
        return service.resumoHoras();
    }

}
