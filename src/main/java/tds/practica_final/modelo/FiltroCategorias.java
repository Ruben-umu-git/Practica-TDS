package tds.practica_final.modelo;

import java.util.Objects;
import java.util.Set;

public class FiltroCategorias implements Filtro {
    private final Set<Categoria> categorias;

    public FiltroCategorias(Set<Categoria> categorias) {
        this.categorias = Set.copyOf(Objects.requireNonNull(categorias, "El conjunto de categorías es obligatorio"));
    }

    @Override
    public boolean cumple(Gasto gasto) {
        // usa la igualdad definida por el modelo de categoría.
        return categorias.contains(Objects.requireNonNull(gasto, "El gasto es obligatorio").getCategoria());
    }
}
