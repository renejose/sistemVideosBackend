package com.ingeniossoft.proyetovideos.pregunta;

import java.util.List;

public interface PreguntaService {
    List<Pregunta> obtenerTodos();
    List<Pregunta> obtenerPorExamen(Long examenId);
    Pregunta obtenerPorId(Long id);
    Pregunta crearPregunta(Pregunta pregunta);
    Pregunta actualizarPregunta(Long id, Pregunta pregunta);
    void eliminarPregunta(Long id);
}
