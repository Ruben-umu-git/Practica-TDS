package tds.practica_final.modelo;

import java.time.LocalDate;

public class Gasto {
    private int id; // Identificador único para la base de datos (JDBC)
    private String concepto;
    private double cantidad;
    private LocalDate fecha;
    private Categoria categoria;
    private Persona pagador; // Solo en cuentas compartidas; en un gasto personal es null

    // Constructor completo (para los gastos que ya están en la base de datos)
    public Gasto(int id, String concepto, double cantidad, LocalDate fecha, Categoria categoria, Persona pagador) {
        this.id = id;
        setConcepto(concepto);
        setCantidad(cantidad);
        setFecha(fecha);
        setCategoria(categoria);
        this.pagador = pagador;
    }

    // Gasto nuevo de una cuenta compartida, todavía sin guardar
    public Gasto(String concepto, double cantidad, LocalDate fecha, Categoria categoria, Persona pagador) {
        this(-1, concepto, cantidad, fecha, categoria, pagador);
    }

    // Gasto personal nuevo, todavía sin guardar
    public Gasto(String concepto, double cantidad, LocalDate fecha, Categoria categoria) {
        this(concepto, cantidad, fecha, categoria, null);
    }

    // --- Getters y Setters ---

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getConcepto() {
        return concepto;
    }

    public final void setConcepto(String concepto) {
        if (concepto == null) {
            throw new IllegalArgumentException("El concepto no puede ser nulo");
        }
        this.concepto = concepto;
    }

    public double getCantidad() {
        return cantidad;
    }

    public final void setCantidad(double cantidad) {
        if (!Double.isFinite(cantidad) || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        this.cantidad = cantidad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public final void setFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        this.fecha = fecha;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public final void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        this.categoria = categoria;
    }

    public Persona getPagador() {
        return pagador;
    }

    public void setPagador(Persona pagador) {
        this.pagador = pagador;
    }

    @Override
    public String toString() {
        return "Gasto{" +
                "id=" + id +
                ", concepto='" + concepto + '\'' +
                ", cantidad=" + cantidad +
                ", fecha=" + fecha +
                ", categoria=" + categoria +
                ", pagador=" + pagador +
                '}';
    }
}