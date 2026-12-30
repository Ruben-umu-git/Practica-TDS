package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Categoria;

public class CategoriaTest {

    @Test
    public void testNoDistingueMayusculasNiId() {
        Categoria guardada = new Categoria(1, "Ocio");
        Categoria nueva = new Categoria("ocio");

        assertEquals(guardada, nueva);
        assertEquals(guardada.hashCode(), nueva.hashCode());
        assertNotEquals(guardada, new Categoria("Transporte"));
    }

    @Test
    public void testNombreVacioNoValido() {
        assertThrows(IllegalArgumentException.class, () -> new Categoria(" "));
    }
}