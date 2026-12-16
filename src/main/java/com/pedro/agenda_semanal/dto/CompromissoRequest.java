package com.pedro.agenda_semanal.dto;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.model.Dia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record CompromissoRequest(
        @NotBlank(message = "O titulo é obrigatório")
        @Size(max = 100, message = "O titulo deve ter no maximo 100 caracteres")
        String titulo,

        @NotNull(message = "O dia é obrigatório")
        Dia dia,

        @NotNull(message = "O horário de inicio é obrigatório")
        LocalTime inicio,

        @NotNull(message = "O horário de fim é obrigatório")
        LocalTime fim,

        @NotNull(message = "A categoria é obrigatporio")
        Categoria categoria)
    {
    public Compromisso paraEntidade() {
        return new Compromisso(null, titulo, dia, inicio, fim, categoria);
    }

}
