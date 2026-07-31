package com.ingeniossoft.proyetovideos.video;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Override
    public List<Video> obtenerTodos() {
        return videoRepository.findAll();
    }

    @Override
    public Video obtenerPorLeccion(Long leccionId) {
        return videoRepository.findByLeccionId(leccionId)
                .orElseThrow(() -> new ResourceNotFoundException("Video no encontrado para la lección ID: " + leccionId));
    }

    @Override
    public Video obtenerPorId(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video no encontrado con ID: " + id));
    }

    @Override
    public Video crearVideo(Video video) {
        return videoRepository.save(video);
    }

    @Override
    public Video actualizarVideo(Long id, Video video) {
        Video existente = obtenerPorId(id);
        existente.setUrl(video.getUrl());
        existente.setDuracionSegundos(video.getDuracionSegundos());
        existente.setLeccion(video.getLeccion());
        return videoRepository.save(existente);
    }

    @Override
    public void eliminarVideo(Long id) {
        Video existente = obtenerPorId(id);
        videoRepository.delete(existente);
    }
}
