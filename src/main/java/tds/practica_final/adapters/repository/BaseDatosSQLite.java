package tds.practica_final.adapters.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/*
  Abre las conexiones con la base de datos SQLite y crea las tablas si no existen.
  Los repositorios la usan para no repetir este código en cada uno.
 */
public class BaseDatosSQLite {
    private static final String FICHERO = "gastos.db";

    private static final String TABLA_CATEGORIAS = """
            CREATE TABLE IF NOT EXISTS categorias (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL UNIQUE COLLATE NOCASE
            )""";

    // pagador y cuenta_id son NULL en los gastos personales
    private static final String TABLA_GASTOS = """
            CREATE TABLE IF NOT EXISTS gastos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                concepto TEXT NOT NULL,
                cantidad REAL NOT NULL,
                fecha TEXT NOT NULL,
                categoria_id INTEGER NOT NULL REFERENCES categorias(id),
                pagador TEXT,
                cuenta_id INTEGER
            )""";

    private final String url;

    // Base de datos de la aplicación
    public BaseDatosSQLite() {
        this(FICHERO);
    }

    // Permite usar otro fichero, por ejemplo uno temporal en las pruebas
    public BaseDatosSQLite(String fichero) {
        if (fichero == null || fichero.isBlank()) {
            throw new IllegalArgumentException("El fichero de la base de datos es obligatorio");
        }
        this.url = "jdbc:sqlite:" + fichero;
        crearTablas();
    }

    // Quien abre la conexión tiene que cerrarla, con un try-with-resources
    public Connection abrirConexion() throws SQLException {
        Connection conexion = DriverManager.getConnection(url);
        // SQLite no comprueba las claves ajenas si no se le pide en cada conexión
        try (Statement sentencia = conexion.createStatement()) {
            sentencia.execute("PRAGMA foreign_keys = ON");
        }
        return conexion;
    }

    private void crearTablas() {
        try (Connection conexion = abrirConexion();
                Statement sentencia = conexion.createStatement()) {
            sentencia.execute(TABLA_CATEGORIAS);
            sentencia.execute(TABLA_GASTOS);
        } catch (SQLException e) {
            throw new RuntimeException("Error al crear las tablas", e);
        }
    }
}
