package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import tds.practica_final.adapters.repository.BaseDatosSQLite;
import tds.practica_final.adapters.repository.CategoriaRepositorySQLiteImpl;
import tds.practica_final.adapters.repository.GastoRepository;
import tds.practica_final.adapters.repository.GastoRepositorySQLiteImpl;
import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.Gasto;

public class GastoRepositoryTest {
    private static final LocalDate FECHA = LocalDate.of(2026, 7, 20);

    @TempDir
    Path carpeta;

    private GastoRepository repositorio;
    private Categoria alimentacion;
    private Categoria transporte;

    @BeforeEach
    public void prepararRepositorio() {
        BaseDatosSQLite baseDatos = new BaseDatosSQLite(carpeta.resolve("prueba.db").toString());
        repositorio = new GastoRepositorySQLiteImpl(baseDatos);

        // Las dos primeras de serie, que ya tienen id
        List<Categoria> categorias = new CategoriaRepositorySQLiteImpl(baseDatos).obtenerTodasLasCategorias();
        alimentacion = categorias.get(0);
        transporte = categorias.get(1);
    }

    @Test
    public void testAñadirYObtener() {
        Gasto gasto = new Gasto("Compra semanal", 55.20, FECHA, alimentacion);
        repositorio.añadirGasto(gasto);
        assertTrue(gasto.getId() > 0);

        Gasto recuperado = repositorio.obtenerGasto(gasto.getId());
        assertEquals("Compra semanal", recuperado.getConcepto());
        assertEquals(55.20, recuperado.getCantidad());
        assertEquals(FECHA, recuperado.getFecha());
        assertEquals(alimentacion, recuperado.getCategoria());
        assertEquals(alimentacion.getId(), recuperado.getCategoria().getId());
        assertNull(recuperado.getPagador());
    }

    @Test
    public void testActualizar() {
        Gasto gasto = new Gasto("Autobús", 2.0, FECHA, alimentacion);
        repositorio.añadirGasto(gasto);

        gasto.setCantidad(3.5);
        gasto.setCategoria(transporte);
        repositorio.actualizarGasto(gasto);

        Gasto recuperado = repositorio.obtenerGasto(gasto.getId());
        assertEquals(3.5, recuperado.getCantidad());
        assertEquals(transporte, recuperado.getCategoria());
    }

    @Test
    public void testBorrar() {
        Gasto gasto = new Gasto("Autobús", 2.0, FECHA, transporte);
        repositorio.añadirGasto(gasto);

        repositorio.borrarGasto(gasto.getId());

        assertNull(repositorio.obtenerGasto(gasto.getId()));
        assertTrue(repositorio.obtenerTodosLosGastos().isEmpty());
    }

    @Test
    public void testLosMasRecientesPrimero() {
        repositorio.añadirGasto(new Gasto("Antiguo", 10, FECHA, transporte));
        repositorio.añadirGasto(new Gasto("Reciente", 20, FECHA.plusDays(1), transporte));

        List<String> conceptos = repositorio.obtenerTodosLosGastos().stream()
                .map(Gasto::getConcepto)
                .toList();
        assertEquals(List.of("Reciente", "Antiguo"), conceptos);
    }

    @Test
    public void testLaCategoriaTieneQueEstarGuardada() {
        Gasto gasto = new Gasto("Hotel", 80, FECHA, new Categoria("Viajes"));
        assertThrows(RuntimeException.class, () -> repositorio.añadirGasto(gasto));
    }
}