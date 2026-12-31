package tds.practica_final.modelo;

import java.util.List;
import java.util.Objects;

public class FiltroCombinado implements Filtro {
    private final List<Filtro> filtros;

    public FiltroCombinado(List<Filtro> filtros) {
        this.filtros = List.copyOf(Objects.requireNonNull(filtros, "La lista de filtros es obligatoria"));
    }

    @Override
    public boolean cumple(Gasto gasto) {
        Objects.requireNonNull(gasto, "El gasto es obligatorio");
        // el gasto pasa solo si todos los filtros internos lo aceptan.
        return filtros.stream().allMatch(filtro -> filtro.cumple(gasto));
    }
}
