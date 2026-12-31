package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.Filtro;
import tds.practica_final.modelo.FiltroCategorias;
import tds.practica_final.modelo.FiltroCombinado;
import tds.practica_final.modelo.FiltroFechas;
import tds.practica_final.modelo.FiltroMeses;
import tds.practica_final.modelo.Gasto;

class FiltroTest {
    private final Categoria transporte = new Categoria("Transporte");

    @Test
    void filtraTransportesDeJulioYAgosto() {
        Filtro filtro = new FiltroCombinado(List.of(
                new FiltroCategorias(Set.of(transporte)),
                new FiltroMeses(Set.of(Month.JULY, Month.AUGUST))));

        assertTrue(filtro.cumple(gasto(LocalDate.of(2026, 7, 10), transporte)));
        assertTrue(filtro.cumple(gasto(LocalDate.of(2026, 8, 10), transporte)));
        assertFalse(filtro.cumple(gasto(LocalDate.of(2026, 9, 10), transporte)));
        assertFalse(filtro.cumple(gasto(LocalDate.of(2026, 7, 10), new Categoria("Ocio"))));
    }

    @Test
    void filtroDeFechasIncluyeAmbosExtremos() {
        FiltroFechas filtro = new FiltroFechas(
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 7, 31));

        assertTrue(filtro.cumple(gasto(LocalDate.of(2026, 7, 1), transporte)));
        assertTrue(filtro.cumple(gasto(LocalDate.of(2026, 7, 31), transporte)));
        assertFalse(filtro.cumple(gasto(LocalDate.of(2026, 6, 30), transporte)));
        assertFalse(filtro.cumple(gasto(LocalDate.of(2026, 8, 1), transporte)));
    }

    @Test
    void rechazaLimitesNulosOInvertidosYEntradasNulas() {
        assertThrows(NullPointerException.class, () -> new FiltroMeses(null));
        assertThrows(NullPointerException.class, () -> new FiltroCategorias(null));
        assertThrows(NullPointerException.class, () -> new FiltroCombinado(null));
        assertThrows(NullPointerException.class,
                () -> new FiltroFechas(null, LocalDate.of(2026, 7, 31)));
        assertThrows(IllegalArgumentException.class,
                () -> new FiltroFechas(LocalDate.of(2026, 8, 1), LocalDate.of(2026, 7, 31)));
        assertThrows(NullPointerException.class, () -> new FiltroMeses(Set.of()).cumple(null));
    }

    private Gasto gasto(LocalDate fecha, Categoria categoria) {
        return new Gasto("gasto", 10, fecha, categoria);
    }
}
