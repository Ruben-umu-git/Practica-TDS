package tds.practica_final.modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Objects;

public class PeriodoSemanal implements EstrategiaPeriodo {
    @Override
    public boolean mismoPeriodo(LocalDate fecha1, LocalDate fecha2) {
        // comparar los lunes de inicio también cubre correctamente el cambio de año.
        LocalDate inicio1 = inicioDeSemana(fecha1);
        LocalDate inicio2 = inicioDeSemana(fecha2);
        return inicio1.equals(inicio2);
    }

    private LocalDate inicioDeSemana(LocalDate fecha) {
        return Objects.requireNonNull(fecha, "La fecha es obligatoria")
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }
}
