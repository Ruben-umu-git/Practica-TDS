package tds.practica_final.adapters.importador;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/*
  Lo que necesita el importador: leer un fichero y obtener sus gastos, tenga el formato que tenga.
 */

public interface LectorGastos {
    List<GastoImportado> leer(Path fichero) throws IOException;
}
