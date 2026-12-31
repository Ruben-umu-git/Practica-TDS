package tds.practica_final.modelo;

/*
  Parte de los gastos que asume una persona en una cuenta compartida.
 */

public class Participacion {
    private final Persona persona;
    private final double porcentaje; // De 0 a 100

    public Participacion(Persona persona, double porcentaje) {
        if (persona == null) {
            throw new IllegalArgumentException("La persona es obligatoria");
        }
        if (!Double.isFinite(porcentaje) || porcentaje <= 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe ser mayor que 0 y como mucho 100");
        }
        this.persona = persona;
        this.porcentaje = porcentaje;
    }

    public Persona getPersona() {
        return persona;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    @Override
    public String toString() {
        return persona + " (" + porcentaje + " %)";
    }
}
