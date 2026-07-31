package com.ingeniossoft.proyetovideos.examen;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExamenServiceImpl implements ExamenService {

    @Autowired
    private ExamenRepository examenRepository;

    @Override
    public List<Examen> obtenerTodos() {
        return examenRepository.findAll();
    }

    @Override
    public List<Examen> obtenerPorCurso(Long cursoId) {
        return examenRepository.findByCursoId(cursoId);
    }

    @Override
    public Examen obtenerPorId(Long id) {
        return examenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Examen no encontrado con ID: " + id));
    }

    @Override
    public Examen crearExamen(Examen examen) {
        return examenRepository.save(examen);
    }

    @Override
    public Examen actualizarExamen(Long id, Examen examen) {
        Examen existente = obtenerPorId(id);
        existente.setTitulo(examen.getTitulo());
        existente.setCurso(examen.getCurso());
        return examenRepository.save(existente);
    }

    @Override
    public void eliminarExamen(Long id) {
        Examen existente = obtenerPorId(id);
        examenRepository.delete(existente);
    }
}
