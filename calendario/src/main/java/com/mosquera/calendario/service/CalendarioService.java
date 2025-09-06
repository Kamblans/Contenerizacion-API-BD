package com.mosquera.calendario.service;

import com.mosquera.calendario.entity.Calendario;
import com.mosquera.calendario.entity.Pais;
import com.mosquera.calendario.entity.TipoDia;
import com.mosquera.calendario.repository.CalendarioRepository;
import com.mosquera.calendario.repository.PaisRepository;
import com.mosquera.calendario.repository.TipoDiaRepository;
import com.mosquera.calendario.util.CalendarioRules;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
public class CalendarioService {

    private final CalendarioRepository calendarioRepo;
    private final PaisRepository paisRepo;
    private final TipoDiaRepository tipoDiaRepo;
    private final FestivoService festivoService;

    public CalendarioService(CalendarioRepository calendarioRepo,
                             PaisRepository paisRepo,
                             TipoDiaRepository tipoDiaRepo,
                             FestivoService festivoService) {
        this.calendarioRepo = calendarioRepo;
        this.paisRepo = paisRepo;
        this.tipoDiaRepo = tipoDiaRepo;
        this.festivoService = festivoService;
    }

    public boolean generarCalendario(Integer idPais, int anio) {
        Pais pais = paisRepo.findById(idPais).orElseThrow();
        LocalDate inicio = LocalDate.of(anio, 1, 1);
        LocalDate fin = LocalDate.of(anio, 12, 31);

        calendarioRepo.deleteByPais_IdAndFechaBetween(idPais, inicio, fin);

        for (LocalDate fecha = inicio; !fecha.isAfter(fin); fecha = fecha.plusDays(1)) {
            TipoDia tipoDia;
            if (festivoService.esFestivo(idPais, fecha)) {
                tipoDia = tipoDiaRepo.findById(3).orElseThrow(); // festivo
            } else if (fecha.getDayOfWeek() == DayOfWeek.SATURDAY || fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
                tipoDia = tipoDiaRepo.findById(2).orElseThrow(); // fin de semana
            } else {
                tipoDia = tipoDiaRepo.findById(1).orElseThrow(); // laboral
            }

            Calendario cal = new Calendario();
            cal.setFecha(fecha);
            cal.setTipo(tipoDia);
            cal.setDescripcion(CalendarioRules.nombreDiaEs(fecha));
            cal.setPais(pais);
            calendarioRepo.save(cal);
        }
        return true;
    }

    public List<Calendario> listarCalendario(Integer idPais, int anio) {
        LocalDate inicio = LocalDate.of(anio, 1, 1);
        LocalDate fin = LocalDate.of(anio, 12, 31);
        return calendarioRepo.findByPais_IdAndFechaBetween(idPais, inicio, fin);
    }
}
