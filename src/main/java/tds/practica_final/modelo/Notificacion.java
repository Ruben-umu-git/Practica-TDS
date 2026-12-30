package tds.practica_final.modelo;

import java.time.LocalDate;
import java.util.Objects;

public class Notificacion {
    private int id;
    private final String mensaje;
    private final LocalDate fecha;
    private boolean leida;

    public Notificacion(String mensaje, LocalDate fecha) {
        this(-1, mensaje, fecha, false);
    }

    public Notificacion(int id, String mensaje, LocalDate fecha, boolean leida) {
        setId(id);
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }
        this.mensaje = mensaje.trim();
        this.fecha = Objects.requireNonNull(fecha, "La fecha es obligatoria");
        this.leida = leida;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < -1) {
            throw new IllegalArgumentException("El id no puede ser menor que -1");
        }
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public boolean isLeida() {
        return leida;
    }

    // marca la notificación como leída sin eliminarla del historial.
    public void marcarLeida() {
        leida = true;
    }
}
