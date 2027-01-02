package tds.practica_final.adapters.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import tds.practica_final.modelo.Categoria;
import tds.practica_final.modelo.Gasto;

public class GastoRepositorySQLiteImpl implements GastoRepository {
    // El JOIN trae también el nombre de la categoría, que está en otra tabla
    private static final String CONSULTA = """
            SELECT g.id, g.concepto, g.cantidad, g.fecha, c.id AS categoria_id, c.nombre AS categoria
            FROM gastos g JOIN categorias c ON g.categoria_id = c.id
            """;

    private final BaseDatosSQLite baseDatos;

    public GastoRepositorySQLiteImpl(BaseDatosSQLite baseDatos) {
        if (baseDatos == null) {
            throw new IllegalArgumentException("La base de datos es obligatoria");
        }
        this.baseDatos = baseDatos;
    }

    @Override
    public void añadirGasto(Gasto gasto) {
        String sql = "INSERT INTO gastos (concepto, cantidad, fecha, categoria_id) VALUES (?, ?, ?, ?)";
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            rellenarDatos(sentencia, gasto);
            sentencia.executeUpdate();
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (claves.next()) {
                    gasto.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al añadir el gasto", e);
        }
    }

    @Override
    public void borrarGasto(int id) {
        String sql = "DELETE FROM gastos WHERE id = ?";
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al borrar el gasto", e);
        }
    }

    @Override
    public void actualizarGasto(Gasto gasto) {
        String sql = "UPDATE gastos SET concepto = ?, cantidad = ?, fecha = ?, categoria_id = ? WHERE id = ?";
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            rellenarDatos(sentencia, gasto);
            sentencia.setInt(5, gasto.getId());
            sentencia.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el gasto", e);
        }
    }

    // Devuelve null si no hay ningún gasto con ese id
    @Override
    public Gasto obtenerGasto(int id) {
        String sql = CONSULTA + "WHERE g.id = ?";
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? crearGasto(resultado) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener el gasto", e);
        }
    }

    // Los más recientes primero
    @Override
    public List<Gasto> obtenerTodosLosGastos() {
        String sql = CONSULTA + "ORDER BY g.fecha DESC, g.id DESC";
        List<Gasto> gastos = new ArrayList<>();
        try (Connection conexion = baseDatos.abrirConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                gastos.add(crearGasto(resultado));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener los gastos", e);
        }
        return gastos;
    }

    // Los cuatro primeros ? son los mismos al añadir y al actualizar
    private void rellenarDatos(PreparedStatement sentencia, Gasto gasto) throws SQLException {
        sentencia.setString(1, gasto.getConcepto());
        sentencia.setDouble(2, gasto.getCantidad());
        sentencia.setString(3, gasto.getFecha().toString()); // Con el formato 2027-01-02
        sentencia.setInt(4, gasto.getCategoria().getId());
    }

    // Convierte la fila actual en un gasto personal, sin pagador
    private Gasto crearGasto(ResultSet resultado) throws SQLException {
        Categoria categoria = new Categoria(resultado.getInt("categoria_id"), resultado.getString("categoria"));
        return new Gasto(
                resultado.getInt("id"),
                resultado.getString("concepto"),
                resultado.getDouble("cantidad"),
                LocalDate.parse(resultado.getString("fecha")),
                categoria,
                null);
    }
}
