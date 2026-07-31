package com.ingeniossoft.proyetovideos.modulo;

import java.util.List;

public interface ModuloService {
    List<Modulo> obtenerTodos();
    List<Modulo> obtenerPorCurso(Long cursoId);
    Modulo obtenerPorId(Long id);
    Modulo crearModulo(Modulo modulo);
    Modulo actualizarModulo(Long id, Modulo modulo);
    void eliminarModulo(Long id);
}
