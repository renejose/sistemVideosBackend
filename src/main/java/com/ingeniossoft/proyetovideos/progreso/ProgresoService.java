package com.ingeniossoft.proyetovideos.progreso;

import java.util.List;

public interface ProgresoService {
    List<Progreso> obtenerTodos();
    List<Progreso> obtenerPorUsuario(Long usuarioId);
    Progreso obtenerPorUsuarioYLeccion(Long usuarioId, Long leccionId);
    Progreso registrarProgreso(Progreso progreso);
    Progreso actualizarProgreso(Long id, Progreso progreso);
    void eliminarProgreso(Long id);
}
