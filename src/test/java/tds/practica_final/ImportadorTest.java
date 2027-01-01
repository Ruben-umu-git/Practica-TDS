package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import tds.practica_final.adapters.importador.GastoImportado;
import tds.practica_final.adapters.importador.Importador;
import tds.practica_final.adapters.importador.ImportadorCSVBanco;

public class ImportadorTest {
    private static final String CABECERA = "Date,Account,Category,Subcategory,Note,Payer,Amount,Currency";

    // Fichero de ejemplo que dan con la práctica
    private static final Path EJEMPLO = Path.of("src/test/resources/tds-ejemplo-datos-gastos.csv");

    @TempDir
    Path carpeta;

    private final Importador importador = new ImportadorCSVBanco();

    private List<GastoImportado> importarLineas(String... lineas) throws IOException {
        Path fichero = carpeta.resolve("gastos.csv");
        Files.write(fichero, List.of(lineas));
        return importador.importar(fichero);
    }

    @Test
    public void testImportaTodosLosGastosDelEjemplo() throws IOException {
        List<GastoImportado> gastos = importador.importar(EJEMPLO);

        assertEquals(29, gastos.size());
        assertEquals(11, gastos.stream().filter(GastoImportado::esPersonal).count());
        assertEquals(9, gastos.stream().filter(gasto -> "Compartida 1".equals(gasto.getCuenta())).count());
        assertEquals(9, gastos.stream().filter(gasto -> "Compartida 2".equals(gasto.getCuenta())).count());
    }

    @Test
    public void testGastoPersonal() throws IOException {
        GastoImportado gasto = importador.importar(EJEMPLO).get(0);

        assertTrue(gasto.esPersonal());
        assertNull(gasto.getCuenta());
        assertNull(gasto.getPagador());
        assertEquals("Desayuno en cafetería", gasto.getConcepto());
        assertEquals("Comida", gasto.getCategoria());
        assertEquals(4.50, gasto.getCantidad());
        // En el fichero pone 3/2/2022, con el mes delante
        assertEquals(LocalDate.of(2022, 3, 2), gasto.getFecha());
    }

    @Test
    public void testGastoCompartido() throws IOException {
        GastoImportado gasto = importador.importar(EJEMPLO).get(1);

        assertFalse(gasto.esPersonal());
        assertEquals("Compartida 1", gasto.getCuenta());
        assertEquals("Anthony", gasto.getPagador());
        assertEquals("Transporte Público", gasto.getCategoria());
        assertEquals(6.00, gasto.getCantidad());
    }

    @Test
    public void testFicheroSinGastos() throws IOException {
        assertTrue(importarLineas(CABECERA).isEmpty());
    }

    @Test
    public void testFicheroConOtroFormato() {
        assertThrows(IllegalArgumentException.class, () -> importarLineas());
        assertThrows(IllegalArgumentException.class, () -> importarLineas("Fecha;Concepto;Importe"));
    }

    @Test
    public void testFilasNoValidas() {
        // Faltan columnas
        assertThrows(IllegalArgumentException.class,
                () -> importarLineas(CABECERA, "3/2/2022 10:11,Personal,efectivo,Comida"));
        // El mes 13 no existe
        assertThrows(IllegalArgumentException.class,
                () -> importarLineas(CABECERA, "13/2/2022 10:11,Personal,efectivo,Comida,Pan,Me,1.50,EUR"));
        // La cantidad no es un número
        assertThrows(IllegalArgumentException.class,
                () -> importarLineas(CABECERA, "3/2/2022 10:11,Personal,efectivo,Comida,Pan,Me,mucho,EUR"));
        // No son euros
        assertThrows(IllegalArgumentException.class,
                () -> importarLineas(CABECERA, "3/2/2022 10:11,Personal,efectivo,Comida,Pan,Me,1.50,USD"));
        // Gasto compartido sin pagador
        assertThrows(IllegalArgumentException.class,
                () -> importarLineas(CABECERA, "3/2/2022 10:11,Compartida 1,efectivo,Comida,Pan,,1.50,EUR"));
    }

    @Test
    public void testFicheroQueNoExiste() {
        assertThrows(IOException.class, () -> importador.importar(carpeta.resolve("no-existe.csv")));
    }
}
