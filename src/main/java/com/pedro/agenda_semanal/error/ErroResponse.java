package com.pedro.agenda_semanal.error;

import java.util.List;

public record ErroResponse(int status, String erro, List<String> detalhes) {

}