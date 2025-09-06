package com.mosquera.calendario.repository;

import com.mosquera.calendario.entity.Festivo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FestivoRepository extends JpaRepository<Festivo, Integer> {
    List<Festivo> findByPais_Id(Integer idPais);
}
