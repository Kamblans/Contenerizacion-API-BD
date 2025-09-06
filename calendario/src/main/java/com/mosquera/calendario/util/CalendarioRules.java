package com.mosquera.calendario.util;

import java.time.DayOfWeek;
import java.time.LocalDate;

public final class CalendarioRules {
    private CalendarioRules() {}

    // Cálculo siguiendo la fórmula del enunciado:
    // a = año % 19, b = año % 4, c = año % 7, d = (19a+24) % 30
    // dias = d + (2b + 4c + 6d + 5) % 7  -> días después del 15 de marzo para Domingo de Ramos
    // Domingo de Pascua = Domingo de Ramos + 7 días
    public static LocalDate domingoDePascua(int year) {
        int a = year % 19;
        int b = year % 4;
        int c = year % 7;
        int d = (19 * a + 24) % 30;
        int dias = (d + (2 * b + 4 * c + 6 * d + 5) % 7);
        LocalDate domingoRamos = LocalDate.of(year, 3, 15).plusDays(dias);
        return domingoRamos.plusDays(7);
    }

    public static LocalDate siguienteLunes(LocalDate fecha) {
        DayOfWeek dow = fecha.getDayOfWeek();
        if (dow == DayOfWeek.MONDAY) return fecha;
        int add = (DayOfWeek.MONDAY.getValue() - dow.getValue() + 7) % 7;
        return fecha.plusDays(add == 0 ? 7 : add); // siempre al "siguiente" lunes
    }

    public static String nombreDiaEs(LocalDate fecha) {
        return switch (fecha.getDayOfWeek()) {
            case MONDAY -> "Lunes";
            case TUESDAY -> "Martes";
            case WEDNESDAY -> "Miércoles";
            case THURSDAY -> "Jueves";
            case FRIDAY -> "Viernes";
            case SATURDAY -> "Sábado";
            case SUNDAY -> "Domingo";
        };
    }
}
