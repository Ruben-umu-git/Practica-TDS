package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Participacion;
import tds.practica_final.modelo.Persona;

public class ParticipacionTest {

    @Test
    public void testCrearParticipacion() {
        Participacion participacion = new Participacion(new Persona("Raquel"), 40);
        assertEquals(new Persona("Raquel"), participacion.getPersona());
        assertEquals(40, participacion.getPorcentaje());
    }

    @Test
    public void testDatosNoValidos() {
        Persona raquel = new Persona("Raquel");
        assertThrows(IllegalArgumentException.class, () -> new Participacion(null, 40));
        assertThrows(IllegalArgumentException.class, () -> new Participacion(raquel, 0));
        assertThrows(IllegalArgumentException.class, () -> new Participacion(raquel, -10));
        assertThrows(IllegalArgumentException.class, () -> new Participacion(raquel, 101));
    }
}
