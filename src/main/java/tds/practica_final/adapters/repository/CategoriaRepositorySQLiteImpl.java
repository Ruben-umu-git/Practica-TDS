package tds.practica_final.adapters.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import tds.practica_final.modelo.Categoria;

public class CategoriaRepositorySQLiteImpl implements CategoriaRepository {
    private static final List<String> CATEGORIAS_DE_SERIE = List.of(
            "Alimentación", "Transporte", "Entretenimiento", "Vivienda", "Salud", "Otros");

    private final BaseDatosSQLite baseDatos;

    public CategoriaRepositorySQLiteImpl(BaseDatosSQLite baseDatos) {
        if (baseDatos == null) {
            throw new IllegalArgumentException("La base de datos es obligatoria");
        }
        this.baseDatos = baseDatos;
        añadirCategoriasDeSerie();
    }

    // Solo la primera vez, cuando todavía no hay ninguna categoría guardada
    private void añadirCategoriasDeSerie() {
        if (obtenerTodasLasCategorias().isEmpty()) {
            CATEGORIAS_DE_SERIE.stream()
                    .map(Categoria::new)
                    .forEach(this::añadirCategoria);
        }
    }

    @Override
    public void añadirCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        if (obtenerTodasLasCategorias().contains(categoria)) {
            throw new IllegalArgumentException("Ya existe la categoría " + categoria.getNombre());
        }
        String sql = "INSERT INTO categorias (nombre) VALUES (?)";
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            sentencia.setString(1, categoria.getNombre());
            sentencia.executeUpdate();
            // La base de datos elige el id, y se lo ponemos al objeto
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (claves.next()) {
                    categoria.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al añadir la categoría", e);
        }
    }

    @Override
    public List<Categoria> obtenerTodasLasCategorias() {
        String sql = "SELECT id, nombre FROM categorias ORDER BY id";
        List<Categoria> categorias = new ArrayList<>();
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                categorias.add(new Categoria(resultado.getInt("id"), resultado.getString("nombre")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener las categorías", e);
        }
        return categorias;
    }
}