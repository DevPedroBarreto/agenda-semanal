package com.pedro.agenda_semanal.dto;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.model.Dia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record CompromissoRequest(
        @NotBlank(message = "O título é obrigatório")
        @Size(max = 100, message = "O título deve ter no máximo 100 caracteres")
        String titulo,

        @NotNull(message = "O dia é obrigatório")
        Dia dia,

        @NotNull(message = "O horário de início é obrigatório")
        LocalTime inicio,

        @NotNull(message = "O horário de fim é obrigatório")
        LocalTime fim,

        @NotNull(message = "A categoria é obrigatória")
        Categoria categoria)
    {
    public Compromisso paraEntidade() {
        return new Compromisso(null, titulo, dia, inicio, fim, categoria);
    }

}
