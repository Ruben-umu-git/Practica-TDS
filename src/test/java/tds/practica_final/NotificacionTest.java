package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import tds.practica_final.modelo.Notificacion;

class NotificacionTest {
    @Test
    void seCreaComoNoLeidaYSePuedeMarcarComoLeida() {
        LocalDate fecha = LocalDate.of(2026, 12, 30);
        Notificacion notificacion = new Notificacion("  límite superado  ", fecha);

        assertEquals(-1, notificacion.getId());
        assertEquals("límite superado", notificacion.getMensaje());
        assertEquals(fecha, notificacion.getFecha());
        assertFalse(notificacion.isLeida());

        notificacion.marcarLeida();

        assertTrue(notificacion.isLeida());
    }

    @Test
    void rechazaDatosNoValidos() {
        assertThrows(IllegalArgumentException.class,
                () -> new Notificacion(" ", LocalDate.of(2026, 12, 30)));
        assertThrows(NullPointerException.class, () -> new Notificacion("mensaje", null));
    }
}
