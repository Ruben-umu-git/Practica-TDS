package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.CuentaCompartida;
import tds.practica_final.modelo.Gasto;
import tds.practica_final.modelo.Participacion;
import tds.practica_final.modelo.Persona;

public class CuentaCompartidaTest {
    private static final double MARGEN = 0.001;

    private final Persona raquel = new Persona("Raquel");
    private final Persona luis = new Persona("Luis");
    private final Persona maria = new Persona("María");
    private CuentaCompartida cuenta;

    @BeforeEach
    public void crearCuenta() {
        cuenta = CuentaCompartida.aPartesIguales("Piso", List.of(raquel, luis, maria));
    }

    private Gasto gasto(int id, double cantidad, Persona pagador) {
        return new Gasto(id, "Compra", cantidad, LocalDate.of(2026, 12, 30), new Categoria("Comida"), pagador);
    }

    private void comprobarSaldos(double saldoRaquel, double saldoLuis, double saldoMaria) {
        assertEquals(saldoRaquel, cuenta.calcularSaldo(raquel), MARGEN);
        assertEquals(saldoLuis, cuenta.calcularSaldo(luis), MARGEN);
        assertEquals(saldoMaria, cuenta.calcularSaldo(maria), MARGEN);
    }

    @Test
    public void testCuentaNuevaTieneLosSaldosACero() {
        assertEquals("Piso", cuenta.getNombre());
        assertEquals(List.of(raquel, luis, maria), cuenta.getPersonas());
        assertTrue(cuenta.getGastos().isEmpty());
        comprobarSaldos(0, 0, 0);
    }

    // Ejemplo del enunciado
    @Test
    public void testSaldosAPartesIguales() {
        cuenta.añadirGasto(gasto(1, 30, raquel));
        comprobarSaldos(20, -10, -10);

        cuenta.añadirGasto(gasto(2, 9, luis));
        comprobarSaldos(17, -4, -13);
    }

    @Test
    public void testSaldosConPorcentajes() {
        cuenta = new CuentaCompartida("Viaje", List.of(
                new Participacion(raquel, 40),
                new Participacion(luis, 30),
                new Participacion(maria, 30)));

        cuenta.añadirGasto(gasto(1, 30, raquel));
        comprobarSaldos(18, -9, -9);
    }

    @Test
    public void testSaldoRedondeadoADosDecimales() {
        cuenta.añadirGasto(gasto(1, 10, raquel));
        assertEquals(6.67, cuenta.calcularSaldo(raquel));
        assertEquals(-3.33, cuenta.calcularSaldo(luis));
    }

    @Test
    public void testBorrarGastoActualizaLosSaldos() {
        cuenta.añadirGasto(gasto(1, 30, raquel));
        cuenta.añadirGasto(gasto(2, 9, luis));

        cuenta.borrarGasto(2);

        assertEquals(1, cuenta.getGastos().size());
        comprobarSaldos(20, -10, -10);
    }

    @Test
    public void testElGastoLoPagaAlguienDeLaCuenta() {
        CuentaCompartida pareja = CuentaCompartida.aPartesIguales("Cena", List.of(raquel, luis));

        assertThrows(IllegalArgumentException.class, () -> pareja.añadirGasto(null));
        assertThrows(IllegalArgumentException.class, () -> pareja.añadirGasto(gasto(1, 30, null)));
        assertThrows(IllegalArgumentException.class, () -> pareja.añadirGasto(gasto(1, 30, maria)));
        assertTrue(pareja.getGastos().isEmpty());
    }

    @Test
    public void testSaldoDeAlguienQueNoEstaEnLaCuenta() {
        assertThrows(IllegalArgumentException.class, () -> cuenta.calcularSaldo(new Persona("Pedro")));
    }

    @Test
    public void testLasPersonasNoSePuedenCambiar() {
        assertThrows(UnsupportedOperationException.class, () -> cuenta.getPersonas().remove(raquel));
        assertThrows(UnsupportedOperationException.class, () -> cuenta.getParticipaciones().clear());
    }

    @Test
    public void testCuentasNoValidas() {
        // Sin nombre
        assertThrows(IllegalArgumentException.class,
                () -> CuentaCompartida.aPartesIguales(" ", List.of(raquel, luis)));
        // Con una sola persona
        assertThrows(IllegalArgumentException.class,
                () -> CuentaCompartida.aPartesIguales("Piso", List.of(raquel)));
        // Con una persona repetida
        assertThrows(IllegalArgumentException.class,
                () -> CuentaCompartida.aPartesIguales("Piso", List.of(raquel, new Persona("raquel"))));
        // Con porcentajes que no suman 100
        assertThrows(IllegalArgumentException.class,
                () -> new CuentaCompartida("Piso", List.of(new Participacion(raquel, 40), new Participacion(luis, 50))));
    }
}
