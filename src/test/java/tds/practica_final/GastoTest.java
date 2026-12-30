package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.Gasto;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import tds.practica_final.modelo.Persona;

public class GastoTest {

    @Test
    public void testCrearGastoConId() {
        LocalDate fecha = LocalDate.of(2026, 6, 15);
        Gasto gasto = new Gasto(1, "Supermercado", 45.50, fecha, new Categoria("Alimentación"), new Persona("Raquel"));
        assertEquals(1, gasto.getId());
        assertEquals("Supermercado", gasto.getConcepto());
        assertEquals(45.50, gasto.getCantidad());
        assertEquals(fecha, gasto.getFecha());
        assertEquals(new Categoria("Alimentación"), gasto.getCategoria());
        assertEquals(new Persona("Raquel"), gasto.getPagador());
    }

    @Test
    public void testCrearGastoSinId() {
        LocalDate fecha = LocalDate.now();
        Gasto gasto = new Gasto("Gasolina", 30.0, fecha, new Categoria("Transporte"));        
        assertEquals(-1, gasto.getId());
        assertEquals("Gasolina", gasto.getConcepto());
        assertEquals(30.0, gasto.getCantidad());
        assertEquals(new Categoria("Transporte"), gasto.getCategoria());
        assertNull(gasto.getPagador());
    }

    @Test
    public void testModificarGastoSetters() {
        Gasto gasto = new Gasto("Cine", 10.0, LocalDate.now(), new Categoria("Ocio"), new Persona("María"));
        
        gasto.setCantidad(12.50);
        gasto.setConcepto("Cine y palomitas");
 
        assertEquals(12.50, gasto.getCantidad());
        assertEquals("Cine y palomitas", gasto.getConcepto());
    }
    
    @Test
    public void testDatosNoValidos() {
        LocalDate fecha = LocalDate.of(2026, 7, 20);
        Categoria ocio = new Categoria("Ocio");

        assertThrows(IllegalArgumentException.class, () -> new Gasto("Cena", 0, fecha, ocio));
        assertThrows(IllegalArgumentException.class, () -> new Gasto("Cena", 30.0, null, ocio));
        assertThrows(IllegalArgumentException.class, () -> new Gasto("Cena", 30.0, fecha, null));
    }

    @Test
    public void testCrearCategoria() {
        Categoria cat = new Categoria(1, "Transporte");
        assertEquals(1, cat.getId());
        assertEquals("Transporte", cat.getNombre());
        assertEquals("Transporte", cat.toString());
    }
}