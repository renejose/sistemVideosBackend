package com.ingeniossoft.proyetovideos.examen;

import java.util.List;

public interface ExamenService {
    List<Examen> obtenerTodos();
    List<Examen> obtenerPorCurso(Long cursoId);
    Examen obtenerPorId(Long id);
    Examen crearExamen(Examen examen);
    Examen actualizarExamen(Long id, Examen examen);
    void eliminarExamen(Long id);
}
