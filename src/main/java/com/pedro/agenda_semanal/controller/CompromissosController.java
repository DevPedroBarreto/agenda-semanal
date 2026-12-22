package com.pedro.agenda_semanal.controller;

import com.pedro.agenda_semanal.dto.CompromissoRequest;
import com.pedro.agenda_semanal.dto.CompromissoResponse;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.service.CompromissoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Compromissos", description = "Cadastro e consulta da agenda semanal")
public class CompromissosController {

    private final CompromissoService service;

    public CompromissosController(CompromissoService service) {
        this.service = service;
    }

    @Operation(summary = "Listar os compromissos",
            description = "Ordenados por dia e horário. Aceita filtros opcionais por dia e categoria.")
    @GetMapping("/compromissos")
    public List<CompromissoResponse> listar(@RequestParam(required = false) Dia dia, @RequestParam(required = false)Categoria categoria) {

        return service.listar(dia, categoria).stream()
                .map(CompromissoResponse::de)
                .toList();
    }

    @Operation(summary = "Criar um compromisso",
            description = "O fim precisa ser depois do início, e o horário não pode se sobrepor a outro compromisso do mesmo dia.")
    @PostMapping("/compromissos")
    public ResponseEntity<CompromissoResponse> criar(@Valid @RequestBody CompromissoRequest req) {

        Compromisso criado = service.criar(req.paraEntidade()); // ENTRADA: Request → entity
            return ResponseEntity.status(HttpStatus.CREATED).body(CompromissoResponse.de(criado)); // SAÍDA: entity → Response

    }

    @Operation(summary = "Deletar um compromisso",
            description = "Remove o compromisso do ID informado. Retorna 404 se ele não existir.")
    @DeleteMapping("/compromissos/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (service.deletar(id)) {
            return ResponseEntity.noContent().build();    // 204: apagou, nada para devolver
        }
        return ResponseEntity.notFound().build();         // 404: não existia
    }

    @Operation(summary = "Buscar um compromisso",
            description = "Busca o compromisso do ID informado. Retorna 404 se ele não existir.")

    @GetMapping("/compromissos/{id}")
    public ResponseEntity<CompromissoResponse> buscar(@PathVariable Long id) {
        Optional<Compromisso> c = service.buscar(id);
        if (c.isPresent()) {
            return ResponseEntity.ok(CompromissoResponse.de(c.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Atualizar um compromisso",
            description = "Envie o JSON completo, mesmo os campos que não mudaram. Valem as mesmas regras de horário do cadastro.")
    @PutMapping("/compromissos/{id}")
    public ResponseEntity<CompromissoResponse> atualizar(@PathVariable Long id, @Valid @RequestBody CompromissoRequest req) {

            Optional<Compromisso> atualizado = service.atualizar(id, req.paraEntidade());
            if (atualizado.isPresent()) {
                return ResponseEntity.ok(CompromissoResponse.de(atualizado.get())); // 200
            }
            return ResponseEntity.notFound().build();             // 404

    }

    @Operation(summary = "Resumir as horas por categoria",
            description = "Soma as horas semanais dedicadas a cada área: profissional, espiritual, atividade física e estudos.")
    @GetMapping("/compromissos/resumo")
    public Map<Categoria, Double> resumo() {
        return service.resumoHoras();
    }

}
