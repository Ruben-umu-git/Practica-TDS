package tds.practica_final.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Alerta {
    private int id;
    private final double limite;
    // define cómo se agrupan las fechas para calcular el gasto del periodo.
    private final EstrategiaPeriodo estrategiaPeriodo;
    // si es nula, la alerta considera gastos de todas las categorías.
    private final Categoria categoria;
    // evita emitir más de una notificación en el mismo periodo.
    private LocalDate ultimoAviso;

    public Alerta(double limite, EstrategiaPeriodo estrategiaPeriodo) {
        this(-1, limite, estrategiaPeriodo, null);
    }

    public Alerta(double limite, EstrategiaPeriodo estrategiaPeriodo, Categoria categoria) {
        this(-1, limite, estrategiaPeriodo, categoria);
    }

    public Alerta(int id, double limite, EstrategiaPeriodo estrategiaPeriodo, Categoria categoria) {
        setId(id);
        if (!Double.isFinite(limite) || limite <= 0) {
            throw new IllegalArgumentException("El límite debe ser mayor que 0");
        }
        this.limite = limite;
        this.estrategiaPeriodo = Objects.requireNonNull(estrategiaPeriodo, "La estrategia de periodo es obligatoria");
        this.categoria = categoria;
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

    public double getLimite() {
        return limite;
    }

    public LocalDate getUltimoAviso() {
        return ultimoAviso;
    }

    public void setUltimoAviso(LocalDate ultimoAviso) {
        this.ultimoAviso = ultimoAviso;
    }

    public EstrategiaPeriodo getEstrategiaPeriodo() {
        return estrategiaPeriodo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    // suma los gastos que coinciden con el periodo y la categoría configurados.
    public double calcularTotal(List<Gasto> gastos, LocalDate fecha) {
        Objects.requireNonNull(gastos, "La lista de gastos es obligatoria");
        Objects.requireNonNull(fecha, "La fecha es obligatoria");

        double total = gastos.stream()
                .map(gasto -> Objects.requireNonNull(gasto, "La lista no puede contener gastos nulos"))
                .filter(gasto -> estrategiaPeriodo.mismoPeriodo(gasto.getFecha(), fecha))
                .filter(gasto -> categoria == null || categoria.equals(gasto.getCategoria()))
                .mapToDouble(Gasto::getCantidad)
                .sum();
        if (!Double.isFinite(total)) {
            throw new IllegalArgumentException("El total calculado no es válido");
        }

        // redondea a céntimos antes de comparar el total con el límite.
        return BigDecimal.valueOf(total).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public Optional<Notificacion> comprobar(List<Gasto> gastos, LocalDate fecha) {
        Objects.requireNonNull(fecha, "La fecha es obligatoria");
        if (calcularTotal(gastos, fecha) <= limite
                || (ultimoAviso != null && estrategiaPeriodo.mismoPeriodo(ultimoAviso, fecha))) {
            return Optional.empty();
        }

        // registra la fecha para no repetir el aviso dentro del periodo actual.
        ultimoAviso = fecha;
        String mensaje = "Se ha superado el límite de " + limite + " €"
                + (categoria == null ? "" : " para la categoría " + categoria.getNombre());
        return Optional.of(new Notificacion(mensaje, fecha));
    }
}
