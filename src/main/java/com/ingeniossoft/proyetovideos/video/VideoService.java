package com.ingeniossoft.proyetovideos.video;

import java.util.List;

public interface VideoService {
    List<Video> obtenerTodos();
    Video obtenerPorLeccion(Long leccionId);
    Video obtenerPorId(Long id);
    Video crearVideo(Video video);
    Video actualizarVideo(Long id, Video video);
    void eliminarVideo(Long id);
}
