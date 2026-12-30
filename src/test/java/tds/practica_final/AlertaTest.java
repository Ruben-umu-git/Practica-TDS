package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Alerta;
import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.Gasto;
import tds.practica_final.modelo.Notificacion;
import tds.practica_final.modelo.PeriodoMensual;
import tds.practica_final.modelo.PeriodoSemanal;

class AlertaTest {
    @Test
    void calculaElTotalDelPeriodoYAvisaUnaSolaVez() {
        Alerta alerta = new Alerta(100, new PeriodoSemanal());
        LocalDate fecha = LocalDate.of(2026, 12, 30);
        Categoria categoria = new Categoria("Comida");
        List<Gasto> gastos = List.of(
                gasto(60, fecha, categoria),
                gasto(50, fecha.plusDays(1), categoria),
                gasto(200, fecha.plusDays(5), categoria));

        assertEquals(110, alerta.calcularTotal(gastos, fecha));
        Optional<Notificacion> notificacion = alerta.comprobar(gastos, fecha);

        assertTrue(notificacion.isPresent());
        assertEquals(fecha, notificacion.get().getFecha());
        assertEquals(fecha, alerta.getUltimoAviso());
        assertFalse(alerta.comprobar(gastos, fecha.plusDays(1)).isPresent());
    }

    @Test
    void puedeVolverAAvisarEnElSiguientePeriodo() {
        Alerta alerta = new Alerta(100, new PeriodoMensual());
        LocalDate diciembre = LocalDate.of(2026, 12, 30);
        LocalDate enero = LocalDate.of(2027, 1, 1);
        Categoria categoria = new Categoria("Comida");
        List<Gasto> gastos = List.of(gasto(101, diciembre, categoria), gasto(101, enero, categoria));

        assertTrue(alerta.comprobar(gastos, diciembre).isPresent());
        assertTrue(alerta.comprobar(gastos, enero).isPresent());
    }

    @Test
    void filtraPorCategoriaCuandoLaAlertaLaTieneConfigurada() {
        Categoria comida = new Categoria("Comida");
        Categoria ocio = new Categoria("Ocio");
        LocalDate fecha = LocalDate.of(2026, 12, 30);
        Alerta alerta = new Alerta(100, new PeriodoMensual(), comida);
        List<Gasto> gastos = List.of(
                gasto(80, fecha, comida),
                gasto(80, fecha, ocio));

        assertEquals(80, alerta.calcularTotal(gastos, fecha));
        assertTrue(alerta.comprobar(gastos, fecha).isEmpty());
    }

    @Test
    void redondeaElTotalACentimosAntesDeComprobarElLimite() {
        Categoria categoria = new Categoria("Comida");
        LocalDate fecha = LocalDate.of(2026, 12, 30);
        Alerta alerta = new Alerta(100, new PeriodoMensual());
        List<Gasto> gastos = List.of(
                gasto(33.10, fecha, categoria),
                gasto(33.20, fecha, categoria),
                gasto(33.70, fecha, categoria));

        assertEquals(100.00, alerta.calcularTotal(gastos, fecha));
        assertTrue(alerta.comprobar(gastos, fecha).isEmpty());
    }

    @Test
    void validaLimiteYGastos() {
        assertThrows(IllegalArgumentException.class, () -> new Alerta(0, new PeriodoSemanal()));

        Alerta alerta = new Alerta(100, new PeriodoSemanal());
        assertThrows(NullPointerException.class, () -> alerta.calcularTotal(null, LocalDate.of(2026, 12, 30)));
        assertThrows(NullPointerException.class, () -> alerta.calcularTotal(List.of(), null));
    }

    private Gasto gasto(double cantidad, LocalDate fecha, Categoria categoria) {
        return new Gasto("gasto", cantidad, fecha, categoria);
    }
}
