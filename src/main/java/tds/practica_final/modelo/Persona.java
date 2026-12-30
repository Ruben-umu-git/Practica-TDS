package tds.practica_final.modelo;

import java.util.Locale;

/*
  Persona que participa en una cuenta compartida.
  Dos personas son iguales si tienen el mismo nombre, sin distinguir mayúsculas.
 */

public class Persona {
	private final String nombre;

    public Persona(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la persona no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Persona otra = (Persona) obj;
        return clave().equals(otra.clave());
    }

    @Override
    public int hashCode() {
        return clave().hashCode();
    }

    // Texto con el que se comparan las personas
    private String clave() {
        return nombre.toLowerCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
