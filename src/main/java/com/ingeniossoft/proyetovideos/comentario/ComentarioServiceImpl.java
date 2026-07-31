package com.ingeniossoft.proyetovideos.comentario;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ComentarioServiceImpl implements ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Override
    public List<Comentario> obtenerTodos() {
        return comentarioRepository.findAll();
    }

    @Override
    public List<Comentario> obtenerPorLeccion(Long leccionId) {
        return comentarioRepository.findByLeccionId(leccionId);
    }

    @Override
    public Comentario obtenerPorId(Long id) {
        return comentarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comentario no encontrado con ID: " + id));
    }

    @Override
    public Comentario crearComentario(Comentario comentario) {
        if (comentario.getFecha() == null) {
            comentario.setFecha(java.time.LocalDateTime.now());
        }
        return comentarioRepository.save(comentario);
    }

    @Override
    public Comentario actualizarComentario(Long id, Comentario comentario) {
        Comentario existente = obtenerPorId(id);
        existente.setContenido(comentario.getContenido());
        return comentarioRepository.save(existente);
    }

    @Override
    public void eliminarComentario(Long id) {
        Comentario existente = obtenerPorId(id);
        comentarioRepository.delete(existente);
    }
}
