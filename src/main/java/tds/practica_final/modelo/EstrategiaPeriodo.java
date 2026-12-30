package tds.practica_final.modelo;

import java.time.LocalDate;

public interface EstrategiaPeriodo {
    // comprueba si dos fechas pertenecen al mismo periodo.
    boolean mismoPeriodo(LocalDate fecha1, LocalDate fecha2);
}
