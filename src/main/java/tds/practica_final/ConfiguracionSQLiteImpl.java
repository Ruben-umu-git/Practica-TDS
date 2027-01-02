package tds.practica_final;

import tds.practica_final.adapters.repository.BaseDatosSQLite;
import tds.practica_final.adapters.repository.CategoriaRepository;
import tds.practica_final.adapters.repository.CategoriaRepositorySQLiteImpl;
import tds.practica_final.adapters.repository.GastoRepository;
import tds.practica_final.adapters.repository.GastoRepositorySQLiteImpl;
import tds.practica_final.controladores.ControladorGastos;

public class ConfiguracionSQLiteImpl extends Configuracion {
    private final ControladorGastos controladorGastos;

    public ConfiguracionSQLiteImpl() {
        BaseDatosSQLite baseDatos = new BaseDatosSQLite();
        GastoRepository gastos = new GastoRepositorySQLiteImpl(baseDatos);
        CategoriaRepository categorias = new CategoriaRepositorySQLiteImpl(baseDatos);

        this.controladorGastos = new ControladorGastos(gastos, categorias);
    }

    @Override
    public ControladorGastos getControladorGastos() {
        return controladorGastos;
    }
}