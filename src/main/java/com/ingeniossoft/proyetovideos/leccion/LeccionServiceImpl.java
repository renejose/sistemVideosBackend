package com.ingeniossoft.proyetovideos.leccion;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeccionServiceImpl implements LeccionService {

    @Autowired
    private LeccionRepository leccionRepository;

    @Override
    public List<Leccion> obtenerTodos() {
        return leccionRepository.findAll();
    }

    @Override
    public List<Leccion> obtenerPorModulo(Long moduloId) {
        return leccionRepository.findByModuloId(moduloId);
    }

    @Override
    public Leccion obtenerPorId(Long id) {
        return leccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lección no encontrada con ID: " + id));
    }

    @Override
    public Leccion crearLeccion(Leccion leccion) {
        return leccionRepository.save(leccion);
    }

    @Override
    public Leccion actualizarLeccion(Long id, Leccion leccion) {
        Leccion existente = obtenerPorId(id);
        existente.setTitulo(leccion.getTitulo());
        existente.setContenido(leccion.getContenido());
        existente.setModulo(leccion.getModulo());
        return leccionRepository.save(existente);
    }

    @Override
    public void eliminarLeccion(Long id) {
        Leccion existente = obtenerPorId(id);
        leccionRepository.delete(existente);
    }
}
