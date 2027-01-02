package tds.practica_final.adapters.importador;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

/*
  Convierte las filas que devuelve LectorCSV en gastos.
  Es la única clase que conoce el formato de este banco.
 */

public class AdaptadorCSVBanco implements LectorGastos {
    private static final String CABECERA = "Date,Account,Category,Subcategory,Note,Payer,Amount,Currency";

    // Posición de cada columna. Category no se usa porque trae la forma de pago
    private static final int FECHA = 0;
    private static final int CUENTA = 1;
    private static final int CATEGORIA = 3;
    private static final int CONCEPTO = 4;
    private static final int PAGADOR = 5;
    private static final int CANTIDAD = 6;
    private static final int MONEDA = 7;
    private static final int COLUMNAS = 8;

    private static final String CUENTA_PERSONAL = "Personal";
    private static final String EUROS = "EUR";

    // El mes va antes que el día: 2/28/2022 11:56
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("M/d/yyyy H:mm");

    private final LectorCSV lector;

    public AdaptadorCSVBanco(LectorCSV lector) {
        if (lector == null) {
            throw new IllegalArgumentException("El lector es obligatorio");
        }
        this.lector = lector;
    }

    @Override
    public List<GastoImportado> leer(Path fichero) throws IOException {
        List<String[]> filas = lector.leerFilas(fichero);
        if (filas.isEmpty() || !String.join(",", filas.get(0)).equals(CABECERA)) {
            throw new IllegalArgumentException("El fichero no tiene el formato de este banco");
        }
        return filas.stream()
                .skip(1) // La cabecera
                .map(this::convertir)
                .toList();
    }

    private GastoImportado convertir(String[] fila) {
        try {
            if (fila.length != COLUMNAS) {
                throw new IllegalArgumentException("Debe tener " + COLUMNAS + " columnas");
            }
            if (!fila[MONEDA].equals(EUROS)) {
                throw new IllegalArgumentException("Solo se admiten gastos en euros");
            }
            LocalDate fecha = LocalDateTime.parse(fila[FECHA], FORMATO_FECHA).toLocalDate();
            double cantidad = Double.parseDouble(fila[CANTIDAD]);

            if (fila[CUENTA].equals(CUENTA_PERSONAL)) {
                return new GastoImportado(fecha, fila[CONCEPTO], fila[CATEGORIA], cantidad);
            }
            return new GastoImportado(fila[CUENTA], fecha, fila[CONCEPTO], fila[CATEGORIA], fila[PAGADOR], cantidad);
        } catch (DateTimeParseException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Fila no válida: " + String.join(",", fila), e);
        }
    }
}
