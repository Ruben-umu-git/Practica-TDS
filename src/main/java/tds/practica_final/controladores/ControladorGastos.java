package tds.practica_final.controladores;

import java.time.LocalDate;
import java.util.List;

import tds.practica_final.adapters.repository.CategoriaRepository;
import tds.practica_final.adapters.repository.GastoRepository;
import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.Filtro;
import tds.practica_final.modelo.Gasto;

/*
  Gestiona los gastos personales y las categorías.
  Lo usan tanto las ventanas como la línea de comandos.
 */
public class ControladorGastos {
    private final GastoRepository repositorioGastos;
    private final CategoriaRepository repositorioCategorias;

    public ControladorGastos(GastoRepository repositorioGastos, CategoriaRepository repositorioCategorias) {
        if (repositorioGastos == null || repositorioCategorias == null) {
            throw new IllegalArgumentException("Los repositorios son obligatorios");
        }
        this.repositorioGastos = repositorioGastos;
        this.repositorioCategorias = repositorioCategorias;
    }

    public void registrarGasto(String concepto, double cantidad, LocalDate fecha, Categoria categoria) {
        Gasto gasto = new Gasto(concepto, cantidad, fecha, categoria);
        repositorioGastos.añadirGasto(gasto);
    }

    public void modificarGasto(int id, String concepto, double cantidad, LocalDate fecha, Categoria categoria) {
        Gasto gasto = buscarGasto(id);
        gasto.setConcepto(concepto);
        gasto.setCantidad(cantidad);
        gasto.setFecha(fecha);
        gasto.setCategoria(categoria);
        repositorioGastos.actualizarGasto(gasto);
    }

    public void borrarGasto(int id) {
        buscarGasto(id);
        repositorioGastos.borrarGasto(id);
    }

    public List<Gasto> getGastos() {
        return repositorioGastos.obtenerTodosLosGastos();
    }

    public List<Gasto> getGastos(Filtro filtro) {
        if (filtro == null) {
            throw new IllegalArgumentException("El filtro es obligatorio");
        }
        return getGastos().stream()
                .filter(filtro::cumple)
                .toList();
    }

    public Categoria crearCategoria(String nombre) {
        Categoria categoria = new Categoria(nombre);
        repositorioCategorias.añadirCategoria(categoria);
        return categoria;
    }

    public List<Categoria> getCategorias() {
        return repositorioCategorias.obtenerTodasLasCategorias();
    }

    private Gasto buscarGasto(int id) {
        Gasto gasto = repositorioGastos.obtenerGasto(id);
        if (gasto == null) {
            throw new IllegalArgumentException("No existe ningún gasto con el id " + id);
        }
        return gasto;
    }
}