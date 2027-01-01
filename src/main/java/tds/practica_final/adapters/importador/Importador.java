package tds.practica_final.adapters.importador;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/*
  Importa los gastos de un fichero sin saber qué formato tiene.
  Cada subclase decide qué lector hace falta (patrón Método Factoría).
 */

public abstract class Importador {

    public List<GastoImportado> importar(Path fichero) throws IOException {
        LectorGastos lector = crearLector();
        return lector.leer(fichero);
    }

    protected abstract LectorGastos crearLector();
}
