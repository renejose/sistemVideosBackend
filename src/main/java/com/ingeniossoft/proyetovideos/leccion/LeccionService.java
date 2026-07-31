package com.ingeniossoft.proyetovideos.leccion;

import java.util.List;

public interface LeccionService {
    List<Leccion> obtenerTodos();
    List<Leccion> obtenerPorModulo(Long moduloId);
    Leccion obtenerPorId(Long id);
    Leccion crearLeccion(Leccion leccion);
    Leccion actualizarLeccion(Long id, Leccion leccion);
    void eliminarLeccion(Long id);
}
