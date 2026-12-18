package com.pedro.agenda_semanal.repository;

import com.pedro.agenda_semanal.model.Compromisso;
import com.pedro.agenda_semanal.model.Dia;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompromissoRepository extends JpaRepository<Compromisso, Long> {
    List<Compromisso> findByDia(Dia dia);
}
