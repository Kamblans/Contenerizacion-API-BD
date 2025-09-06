package com.mosquera.calendario.controller;

import com.mosquera.calendario.dto.FestivoFechaDTO;
import com.mosquera.calendario.entity.Calendario;
import com.mosquera.calendario.service.CalendarioService;
import com.mosquera.calendario.service.FestivoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/calendario")
public class CalendarioController {

    private final FestivoService festivoService;
    private final CalendarioService calendarioService;

    public CalendarioController(FestivoService festivoService, CalendarioService calendarioService) {
        this.festivoService = festivoService;
        this.calendarioService = calendarioService;
    }

    @GetMapping("/verificar/{idPais}/{anio}/{mes}/{dia}")
    public String verificar(@PathVariable Integer idPais,
                            @PathVariable int anio,
                            @PathVariable int mes,
                            @PathVariable int dia) {
        try {
            LocalDate fecha = LocalDate.of(anio, mes, dia);
            return festivoService.esFestivo(idPais, fecha) ? "Es Festivo" : "No es festivo";
        } catch (Exception e) {
            return "Fecha No valida";
        }
    }

    @GetMapping("/festivos/{idPais}/{anio}")
    public List<FestivoFechaDTO> festivos(@PathVariable Integer idPais, @PathVariable int anio) {
        return festivoService.festivosPorPaisYAnio(idPais, anio);
    }

    @GetMapping("/generar/{idPais}/{anio}")
    public boolean generar(@PathVariable Integer idPais, @PathVariable int anio) {
        return calendarioService.generarCalendario(idPais, anio);
    }

    @GetMapping("/listar/{idPais}/{anio}")
    public List<Calendario> listar(@PathVariable Integer idPais, @PathVariable int anio) {
        return calendarioService.listarCalendario(idPais, anio);
    }
}
