package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Persona;

public class PersonaTest {

    @Test
    public void testPersonasConElMismoNombreSonIguales() {
        assertEquals(new Persona("Raquel"), new Persona("raquel"));
        assertEquals(new Persona("Raquel").hashCode(), new Persona("raquel").hashCode());
        assertNotEquals(new Persona("Raquel"), new Persona("Luis"));
    }

    @Test
    public void testNombreVacioNoValido() {
        assertThrows(IllegalArgumentException.class, () -> new Persona("  "));
        assertThrows(IllegalArgumentException.class, () -> new Persona(null));
    }
}