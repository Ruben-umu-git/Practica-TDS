package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.PeriodoMensual;
import tds.practica_final.modelo.PeriodoSemanal;

class PeriodoTest {
    @Test
    void semanaIsoEmpiezaEnLunesInclusoAlCambiarDeAño() {
        PeriodoSemanal periodo = new PeriodoSemanal();

        assertTrue(periodo.mismoPeriodo(LocalDate.of(2026, 12, 30), LocalDate.of(2027, 1, 3)));
        assertFalse(periodo.mismoPeriodo(LocalDate.of(2026, 12, 30), LocalDate.of(2027, 1, 4)));
    }

    @Test
    void fechasDelMismoMesSeConsideranElMismoPeriodo() {
        PeriodoMensual periodo = new PeriodoMensual();

        assertTrue(periodo.mismoPeriodo(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 30)));
        assertFalse(periodo.mismoPeriodo(LocalDate.of(2026, 12, 30), LocalDate.of(2027, 1, 1)));
    }

    @Test
    void periodosRechazanFechasNulas() {
        assertThrows(NullPointerException.class, () -> new PeriodoSemanal().mismoPeriodo(null, LocalDate.now()));
        assertThrows(NullPointerException.class, () -> new PeriodoMensual().mismoPeriodo(LocalDate.now(), null));
    }
}
