package tds.practica_final;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import tds.practica_final.adapters.repository.BaseDatosSQLite;
import tds.practica_final.adapters.repository.CategoriaRepository;
import tds.practica_final.adapters.repository.CategoriaRepositorySQLiteImpl;
import tds.practica_final.modelo.Categoria;

public class CategoriaRepositoryTest {

    // JUnit crea una carpeta temporal para cada prueba y la borra al terminar
    @TempDir
    Path carpeta;

    private CategoriaRepository repositorio;

    @BeforeEach
    public void prepararRepositorio() {
        repositorio = abrirRepositorio();
    }

    @Test
    public void testCategoriasDeSerieSoloLaPrimeraVez() {
        int cuantas = repositorio.obtenerTodasLasCategorias().size();
        assertTrue(repositorio.obtenerTodasLasCategorias().contains(new Categoria("Transporte")));

        // Volver a abrirlo es como cerrar la aplicación y arrancarla otra vez
        assertEquals(cuantas, abrirRepositorio().obtenerTodasLasCategorias().size());
    }

    @Test
    public void testLaCategoriaNuevaSigueAlVolverAAbrir() {
        Categoria viajes = new Categoria("Viajes");
        repositorio.añadirCategoria(viajes);

        assertTrue(viajes.getId() > 0);
        assertTrue(abrirRepositorio().obtenerTodasLasCategorias().contains(viajes));
    }

    @Test
    public void testNoAdmiteCategoriasRepetidas() {
        assertThrows(IllegalArgumentException.class,
                () -> repositorio.añadirCategoria(new Categoria("ALIMENTACIÓN")));
    }

    private CategoriaRepository abrirRepositorio() {
        return new CategoriaRepositorySQLiteImpl(
                new BaseDatosSQLite(carpeta.resolve("prueba.db").toString()));
    }
}