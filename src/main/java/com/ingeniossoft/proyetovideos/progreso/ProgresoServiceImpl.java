package com.ingeniossoft.proyetovideos.progreso;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProgresoServiceImpl implements ProgresoService {

    @Autowired
    private ProgresoRepository progresoRepository;

    @Override
    public List<Progreso> obtenerTodos() {
        return progresoRepository.findAll();
    }

    @Override
    public List<Progreso> obtenerPorUsuario(Long usuarioId) {
        return progresoRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public Progreso obtenerPorUsuarioYLeccion(Long usuarioId, Long leccionId) {
        return progresoRepository.findByUsuarioIdAndLeccionId(usuarioId, leccionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Progreso no encontrado para Usuario ID: " + usuarioId + " y Lección ID: " + leccionId));
    }

    @Override
    public Progreso registrarProgreso(Progreso progreso) {
        // Si ya existe uno para el usuario y lección, lo actualizamos en vez de duplicar
        return progresoRepository.findByUsuarioIdAndLeccionId(progreso.getUsuario().getId(), progreso.getLeccion().getId())
                .map(existente -> {
                    existente.setCompletada(progreso.getCompletada());
                    return progresoRepository.save(existente);
                })
                .orElseGet(() -> progresoRepository.save(progreso));
    }

    @Override
    public Progreso actualizarProgreso(Long id, Progreso progreso) {
        Progreso existente = progresoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Progreso no encontrado con ID: " + id));
        existente.setCompletada(progreso.getCompletada());
        existente.setUsuario(progreso.getUsuario());
        existente.setLeccion(progreso.getLeccion());
        return progresoRepository.save(existente);
    }

    @Override
    public void eliminarProgreso(Long id) {
        Progreso existente = progresoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Progreso no encontrado con ID: " + id));
        progresoRepository.delete(existente);
    }
}
