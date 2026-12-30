package tds.practica_final.modelo;
import java.util.Locale;

public class Categoria {
    private int id;
    private String nombre;

    public Categoria(int id, String nombre) {
        this.id = id;
        setNombre(nombre);
    }

    public Categoria(String nombre) {
        this(-1, nombre);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoría no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }
    
    // El id no se compara: una categoría nueva no lo tiene hasta que se guarda
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Categoria otra = (Categoria) obj;
        return clave().equals(otra.clave());
    }

    @Override
    public int hashCode() {
        return clave().hashCode();
    }

    // Texto con el que se comparan las categorías
    private String clave() {
        return nombre.toLowerCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        return nombre;
    }
}