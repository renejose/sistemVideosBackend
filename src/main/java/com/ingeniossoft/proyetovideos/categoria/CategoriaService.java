package com.ingeniossoft.proyetovideos.categoria;

import java.util.List;

public interface CategoriaService {
    List<Categoria> obtenerTodos();
    Categoria obtenerPorId(Long id);
    Categoria crearCategoria(Categoria categoria);
    Categoria actualizarCategoria(Long id, Categoria categoria);
    void eliminarCategoria(Long id);
}
