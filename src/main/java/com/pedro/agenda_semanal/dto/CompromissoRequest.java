package com.pedro.agenda_semanal.dto;

import com.pedro.agenda_semanal.model.Categoria;
import com.pedro.agenda_semanal.model.Dia;

import java.time.LocalTime;

public record CompromissoRequest(String titulo, Dia dia, LocalTime inicio, LocalTime fim, Categoria categoria) {
}
