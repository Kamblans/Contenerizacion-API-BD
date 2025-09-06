package com.mosquera.calendario.service;

import com.mosquera.calendario.dto.FestivoFechaDTO;
import com.mosquera.calendario.entity.Festivo;
import com.mosquera.calendario.repository.FestivoRepository;
import com.mosquera.calendario.util.CalendarioRules;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class FestivoService {

    private final FestivoRepository festivoRepo;

    public FestivoService(FestivoRepository festivoRepo) {
        this.festivoRepo = festivoRepo;
    }

    public List<FestivoFechaDTO> festivosPorPaisYAnio(Integer idPais, int anio) {
        LocalDate pascua = CalendarioRules.domingoDePascua(anio);
        List<Festivo> defs = festivoRepo.findByPais_Id(idPais);
        List<FestivoFechaDTO> result = new ArrayList<>();

        for (Festivo f : defs) {
            LocalDate fecha;
            switch (f.getTipoFestivo().getId()) {
                case 1 -> fecha = LocalDate.of(anio, f.getMes(), f.getDia());
                case 2 -> fecha = CalendarioRules.siguienteLunes(LocalDate.of(anio, f.getMes(), f.getDia()));
                case 3 -> fecha = pascua.plusDays(f.getDiasPascua());
                case 4 -> fecha = CalendarioRules.siguienteLunes(pascua.plusDays(f.getDiasPascua()));
                default -> throw new IllegalStateException("Tipo festivo no soportado");
            }
            result.add(new FestivoFechaDTO(f.getNombre(), fecha));
        }
        return result;
    }

    public boolean esFestivo(Integer idPais, LocalDate fecha) {
        return festivosPorPaisYAnio(idPais, fecha.getYear())
                .stream()
                .anyMatch(f -> f.fecha().equals(fecha));
    }
}