package tds.practica_final.adapters.repository;

import java.util.List;

import tds.practica_final.modelo.Categoria;

public interface CategoriaRepository {
    void añadirCategoria(Categoria categoria);
    List<Categoria> obtenerTodasLasCategorias();
}