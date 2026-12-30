package tds.practica_final.modelo;

import java.time.LocalDate;
import java.util.Objects;

public class PeriodoMensual implements EstrategiaPeriodo {
    @Override
    public boolean mismoPeriodo(LocalDate fecha1, LocalDate fecha2) {
        LocalDate primera = Objects.requireNonNull(fecha1, "La fecha es obligatoria");
        LocalDate segunda = Objects.requireNonNull(fecha2, "La fecha es obligatoria");
        // se comparan también los años para separar meses con el mismo número.
        return primera.getYear() == segunda.getYear()
                && primera.getMonth() == segunda.getMonth();
    }
}
