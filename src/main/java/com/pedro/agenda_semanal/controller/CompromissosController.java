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

    @Operation(summary = "Criar um compromissos", description = "Cria os compromissos")
    @PostMapping("/compromissos")
    public ResponseEntity<CompromissoResponse> criar(@Valid @RequestBody CompromissoRequest req) {

        Compromisso criado = service.criar(req.paraEntidade()); // ENTRADA: Request → entity
            return ResponseEntity.status(HttpStatus.CREATED).body(CompromissoResponse.de(criado)); // SAÍDA: entity → Response

    }

    @Operation(summary = "Deletar um compromisso", description = "Deleta os compromissos de acordo com o ID informado")
    @DeleteMapping("/compromissos/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (service.deletar(id)) {
            return ResponseEntity.noContent().build();    // 204: apagou, nada para devolver
        }
        return ResponseEntity.notFound().build();         // 404: não existia
    }

    @Operation(summary = "Buscar um compromissos", description = "Busca compromisso especificos de acordo com o ID informado")
    @GetMapping("/compromissos/{id}")
    public ResponseEntity<CompromissoResponse> buscar(@PathVariable Long id) {

        Optional<Compromisso> c = service.buscar(id);
        if (c.isPresent()) {
            return ResponseEntity.ok(CompromissoResponse.de(c.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Atuliza um compromisso", description = "Altera o compromisso. Necessário informar o JSON inteiro, mesmo que não tenha alteração")
    @PutMapping("/compromissos/{id}")
    public ResponseEntity<CompromissoResponse> atualizar(@PathVariable Long id, @Valid @RequestBody CompromissoRequest req) {

            Optional<Compromisso> atualizado = service.atualizar(id, req.paraEntidade());
            if (atualizado.isPresent()) {
                return ResponseEntity.ok(CompromissoResponse.de(atualizado.get())); // 200
            }
            return ResponseEntity.notFound().build();             // 404

    }

    @Operation(summary = "Resumo de horas", description = "Remuso de horas de todas as categorias.")
    @GetMapping("/compromissos/resumo")
    public Map<Categoria, Double> resumo() {
        return service.resumoHoras();
    }

}
