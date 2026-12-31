package tds.practica_final.modelo;

import java.time.Month;
import java.util.Objects;
import java.util.Set;

public class FiltroMeses implements Filtro {
    private final Set<Month> meses;

    public FiltroMeses(Set<Month> meses) {
        this.meses = Set.copyOf(Objects.requireNonNull(meses, "El conjunto de meses es obligatorio"));
    }

    @Override
    public boolean cumple(Gasto gasto) {
        // compara el mes sin tener en cuenta el año.
        return Objects.requireNonNull(gasto, "El gasto es obligatorio").getFecha() != null
                && meses.contains(gasto.getFecha().getMonth());
    }
}
