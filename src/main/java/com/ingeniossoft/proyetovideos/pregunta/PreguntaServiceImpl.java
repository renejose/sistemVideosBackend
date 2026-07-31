package com.ingeniossoft.proyetovideos.pregunta;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PreguntaServiceImpl implements PreguntaService {

    @Autowired
    private PreguntaRepository preguntaRepository;

    @Override
    public List<Pregunta> obtenerTodos() {
        return preguntaRepository.findAll();
    }

    @Override
    public List<Pregunta> obtenerPorExamen(Long examenId) {
        return preguntaRepository.findByExamenId(examenId);
    }

    @Override
    public Pregunta obtenerPorId(Long id) {
        return preguntaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pregunta no encontrada con ID: " + id));
    }

    @Override
    public Pregunta crearPregunta(Pregunta pregunta) {
        return preguntaRepository.save(pregunta);
    }

    @Override
    public Pregunta actualizarPregunta(Long id, Pregunta pregunta) {
        Pregunta existente = obtenerPorId(id);
        existente.setEnunciado(pregunta.getEnunciado());
        existente.setOpciones(pregunta.getOpciones());
        existente.setRespuestaCorrecta(pregunta.getRespuestaCorrecta());
        existente.setExamen(pregunta.getExamen());
        return preguntaRepository.save(existente);
    }

    @Override
    public void eliminarPregunta(Long id) {
        Pregunta existente = obtenerPorId(id);
        preguntaRepository.delete(existente);
    }
}
