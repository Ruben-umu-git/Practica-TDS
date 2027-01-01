package tds.practica_final.adapters.importador;

import java.time.LocalDate;

/*
  Datos de un gasto leído de un fichero, antes de convertirlo en un Gasto.
  La cuenta, la categoría y el pagador son solo nombres, porque todavía no se sabe si existen en la aplicación.
 */

public class GastoImportado {
    private final String cuenta; // null si el gasto es personal
    private final LocalDate fecha;
    private final String concepto;
    private final String categoria;
    private final String pagador; // null si el gasto es personal
    private final double cantidad;

    // Gasto de una cuenta compartida
    public GastoImportado(String cuenta, LocalDate fecha, String concepto, String categoria,
            String pagador, double cantidad) {
        if (fecha == null || concepto == null) {
            throw new IllegalArgumentException("La fecha y el concepto son obligatorios");
        }
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        if (!Double.isFinite(cantidad) || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        if (cuenta != null && (cuenta.isBlank() || pagador == null || pagador.isBlank())) {
            throw new IllegalArgumentException("Un gasto compartido necesita la cuenta y el pagador");
        }
        this.cuenta = cuenta;
        this.fecha = fecha;
        this.concepto = concepto;
        this.categoria = categoria;
        this.pagador = pagador;
        this.cantidad = cantidad;
    }

    // Gasto personal
    public GastoImportado(LocalDate fecha, String concepto, String categoria, double cantidad) {
        this(null, fecha, concepto, categoria, null, cantidad);
    }

    public boolean esPersonal() {
        return cuenta == null;
    }

    public String getCuenta() {
        return cuenta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getConcepto() {
        return concepto;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getPagador() {
        return pagador;
    }

    public double getCantidad() {
        return cantidad;
    }
}
