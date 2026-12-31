package tds.practica_final.modelo;

public interface Filtro {
    // contrato común para evaluar una condición sobre un gasto.
    boolean cumple(Gasto gasto);
}
