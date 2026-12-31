package tds.practica_final.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
  Cuenta de gastos entre varias personas.
  Las personas y sus porcentajes se fijan al crearla y ya no se pueden cambiar.
 */

public class CuentaCompartida {
    // Margen para comparar la suma de porcentajes, porque por ejemplo 100 / 3 no es exacto
    private static final double MARGEN = 0.001;

    private int id; // Identificador único para la base de datos (JDBC)
    private final String nombre;
    private final List<Participacion> participaciones;
    private final List<Gasto> gastos;

    // Constructor completo (para las cuentas que ya están en la base de datos)
    public CuentaCompartida(int id, String nombre, List<Participacion> participaciones) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la cuenta no puede estar vacío");
        }
        comprobarParticipaciones(participaciones);
        this.id = id;
        this.nombre = nombre.trim();
        this.participaciones = new ArrayList<>(participaciones);
        this.gastos = new ArrayList<>();
    }

    // Cuenta nueva con el porcentaje de cada persona, todavía sin guardar
    public CuentaCompartida(String nombre, List<Participacion> participaciones) {
        this(-1, nombre, participaciones);
    }

    // Cuenta nueva en la que todos pagan lo mismo, todavía sin guardar
    public static CuentaCompartida aPartesIguales(String nombre, List<Persona> personas) {
        if (personas == null) {
            throw new IllegalArgumentException("Las personas de la cuenta son obligatorias");
        }
        List<Participacion> participaciones = personas.stream()
                .map(persona -> new Participacion(persona, 100.0 / personas.size()))
                .toList();
        return new CuentaCompartida(nombre, participaciones);
    }

    private void comprobarParticipaciones(List<Participacion> participaciones) {
        if (participaciones == null || participaciones.size() < 2) {
            throw new IllegalArgumentException("Una cuenta compartida necesita al menos dos personas");
        }
        long distintas = participaciones.stream()
                .map(Participacion::getPersona)
                .distinct()
                .count();
        if (distintas != participaciones.size()) {
            throw new IllegalArgumentException("No puede haber personas repetidas en la cuenta");
        }
        double suma = participaciones.stream()
                .mapToDouble(Participacion::getPorcentaje)
                .sum();
        if (Math.abs(suma - 100) > MARGEN) {
            throw new IllegalArgumentException("Los porcentajes deben sumar 100");
        }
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

    public List<Participacion> getParticipaciones() {
        return Collections.unmodifiableList(participaciones);
    }

    public List<Persona> getPersonas() {
        return participaciones.stream()
                .map(Participacion::getPersona)
                .toList();
    }

    public List<Gasto> getGastos() {
        return Collections.unmodifiableList(gastos);
    }

    public void añadirGasto(Gasto gasto) {
        if (gasto == null) {
            throw new IllegalArgumentException("El gasto es obligatorio");
        }
        // Un gasto sin pagador es personal, y aquí tiene que haberlo pagado alguien de la cuenta
        if (gasto.getPagador() == null || !getPersonas().contains(gasto.getPagador())) {
            throw new IllegalArgumentException("El gasto debe haberlo pagado una persona de la cuenta");
        }
        gastos.add(gasto);
    }

    // El gasto tiene que estar guardado, porque hasta entonces no tiene un id propio
    public void borrarGasto(int idGasto) {
        gastos.removeIf(gasto -> gasto.getId() == idGasto);
    }

    // Lo que ha pagado la persona menos la parte que le toca del total.
    // Si es positivo le deben dinero y si es negativo lo debe.
    public double calcularSaldo(Persona persona) {
        double porcentaje = participaciones.stream()
                .filter(participacion -> participacion.getPersona().equals(persona))
                .mapToDouble(Participacion::getPorcentaje)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("La persona no está en la cuenta"));

        double pagado = gastos.stream()
                .filter(gasto -> persona.equals(gasto.getPagador()))
                .mapToDouble(Gasto::getCantidad)
                .sum();
        double total = gastos.stream()
                .mapToDouble(Gasto::getCantidad)
                .sum();

        double saldo = pagado - total * porcentaje / 100;
        return BigDecimal.valueOf(saldo).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    @Override
    public String toString() {
        return nombre;
    }
}
