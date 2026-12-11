package com.pedro.agenda_semanal.dto;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.model.Dia;

import java.time.LocalTime;

public record CompromissoResponse(
        Long id,
        String titulo,
        Dia dia,
        LocalTime inicio,
        LocalTime fim,
        Categoria categoria
) {
    public static CompromissoResponse de(Compromisso c){
        return new CompromissoResponse(
                c.getId(),
                c.getTitulo(),
                c.getDia(),
                c.getInicio(),
                c.getFim(),
                c.getCategoria()
        );
    }
}



