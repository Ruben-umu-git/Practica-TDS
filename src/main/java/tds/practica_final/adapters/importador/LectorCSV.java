package tds.practica_final.adapters.importador;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*
  Lee un fichero de texto separado por comas y devuelve sus filas.
  No sabe qué significa cada columna.
 */

public class LectorCSV {
    private static final String SEPARADOR = ",";

    public List<String[]> leerFilas(Path fichero) throws IOException {
        return Files.readAllLines(fichero).stream()
                .filter(linea -> !linea.isBlank())
                // Con -1 no se pierden las columnas vacías del final
                .map(linea -> linea.split(SEPARADOR, -1))
                .toList();
    }
}
