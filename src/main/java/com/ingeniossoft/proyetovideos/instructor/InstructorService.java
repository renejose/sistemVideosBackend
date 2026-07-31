package com.ingeniossoft.proyetovideos.instructor;

import java.util.List;

public interface InstructorService {
    List<Instructor> obtenerTodos();
    Instructor obtenerPorId(Long id);
    Instructor crearInstructor(Instructor instructor);
    Instructor actualizarInstructor(Long id, Instructor instructor);
    void eliminarInstructor(Long id);
}
