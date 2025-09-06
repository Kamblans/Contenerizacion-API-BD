package com.mosquera.calendario.repository;

import com.mosquera.calendario.entity.Calendario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CalendarioRepository extends JpaRepository<Calendario, Long> {
    List<Calendario> findByPais_IdAndFechaBetween(Integer idPais, LocalDate start, LocalDate end);
    void deleteByPais_IdAndFechaBetween(Integer idPais, LocalDate start, LocalDate end);
}
