package com.ingeniossoft.proyetovideos.comentario;

import java.util.List;

public interface ComentarioService {
    List<Comentario> obtenerTodos();
    List<Comentario> obtenerPorLeccion(Long leccionId);
    Comentario obtenerPorId(Long id);
    Comentario crearComentario(Comentario comentario);
    Comentario actualizarComentario(Long id, Comentario comentario);
    void eliminarComentario(Long id);
}
