package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import tds.practica_final.adapters.repository.BaseDatosSQLite;
import tds.practica_final.adapters.repository.CategoriaRepositorySQLiteImpl;
import tds.practica_final.adapters.repository.GastoRepositorySQLiteImpl;
import tds.practica_final.controladores.ControladorGastos;
import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.FiltroMeses;
import tds.practica_final.modelo.Gasto;

public class ControladorGastosTest {
    private static final LocalDate JULIO = LocalDate.of(2026, 7, 20);
    private static final LocalDate AGOSTO = LocalDate.of(2026, 8, 3);

    @TempDir
    Path carpeta;

    private ControladorGastos controlador;
    private Categoria ocio;

    @BeforeEach
    public void prepararControlador() {
        BaseDatosSQLite baseDatos = new BaseDatosSQLite(carpeta.resolve("prueba.db").toString());
        controlador = new ControladorGastos(
                new GastoRepositorySQLiteImpl(baseDatos),
                new CategoriaRepositorySQLiteImpl(baseDatos));
        ocio = controlador.crearCategoria("Ocio");
    }

    @Test
    public void testRegistrarYModificar() {
        controlador.registrarGasto("Cena", 30, JULIO, ocio);
        int id = controlador.getGastos().get(0).getId();

        controlador.modificarGasto(id, "Cena con amigos", 35.5, AGOSTO, ocio);

        assertEquals(1, controlador.getGastos().size());
        Gasto gasto = controlador.getGastos().get(0);
        assertEquals("Cena con amigos", gasto.getConcepto());
        assertEquals(35.5, gasto.getCantidad());
        assertEquals(AGOSTO, gasto.getFecha());
    }

    @Test
    public void testUnaModificacionNoValidaNoCambiaElGasto() {
        controlador.registrarGasto("Cena", 30, JULIO, ocio);
        int id = controlador.getGastos().get(0).getId();

        assertThrows(IllegalArgumentException.class,
                () -> controlador.modificarGasto(id, "Otra", -5, JULIO, ocio));
        assertEquals("Cena", controlador.getGastos().get(0).getConcepto());
    }

    @Test
    public void testBorrar() {
        controlador.registrarGasto("Cena", 30, JULIO, ocio);

        controlador.borrarGasto(controlador.getGastos().get(0).getId());

        assertTrue(controlador.getGastos().isEmpty());
    }

    @Test
    public void testModificarOBorrarUnGastoQueNoExiste() {
        assertThrows(IllegalArgumentException.class, () -> controlador.borrarGasto(99));
        assertThrows(IllegalArgumentException.class,
                () -> controlador.modificarGasto(99, "Cena", 30, JULIO, ocio));
    }

    @Test
    public void testConsultarConFiltro() {
        controlador.registrarGasto("Cine", 8, JULIO, ocio);
        controlador.registrarGasto("Concierto", 50, AGOSTO, ocio);

        List<Gasto> gastos = controlador.getGastos(new FiltroMeses(Set.of(Month.JULY)));

        assertEquals(1, gastos.size());
        assertEquals("Cine", gastos.get(0).getConcepto());
    }
}