package tds.practica_final.adapters.importador;

public class ImportadorCSVBanco extends Importador {

    @Override
    protected LectorGastos crearLector() {
        return new AdaptadorCSVBanco(new LectorCSV());
    }
}
