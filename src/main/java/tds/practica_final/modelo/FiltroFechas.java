package tds.practica_final.modelo;

import java.time.LocalDate;
import java.util.Objects;

public class FiltroFechas implements Filtro {
    private final LocalDate desde;
    private final LocalDate hasta;

    public FiltroFechas(LocalDate desde, LocalDate hasta) {
        this.desde = Objects.requireNonNull(desde, "La fecha inicial es obligatoria");
        this.hasta = Objects.requireNonNull(hasta, "La fecha final es obligatoria");
        if (desde.isAfter(hasta)) {
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la final");
        }
    }

    @Override
    public boolean cumple(Gasto gasto) {
        LocalDate fecha = Objects.requireNonNull(gasto, "El gasto es obligatorio").getFecha();
        // incluye tanto la fecha inicial como la final.
        return !fecha.isBefore(desde) && !fecha.isAfter(hasta);
    }
}
