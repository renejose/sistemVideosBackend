package com.ingeniossoft.proyetovideos.curso;

import java.util.List;

public interface CursoService {
    List<Curso> obtenerTodos();
    Curso obtenerPorId(Long id);
    Curso crearCurso(Curso curso);
    Curso actualizarCurso(Long id, Curso curso);
    void eliminarCurso(Long id);
}
