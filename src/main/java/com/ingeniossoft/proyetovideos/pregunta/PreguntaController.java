package com.ingeniossoft.proyetovideos.pregunta;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/preguntas")
public class PreguntaController {

    @Autowired
    private PreguntaService preguntaService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Pregunta>>> obtenerTodos() {
        List<Pregunta> preguntas = preguntaService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Preguntas obtenidas exitosamente", preguntas));
    }

    @GetMapping("/examen/{examenId}")
    public ResponseEntity<ApiResponse<List<Pregunta>>> obtenerPorExamen(@PathVariable Long examenId) {
        List<Pregunta> preguntas = preguntaService.obtenerPorExamen(examenId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Preguntas del examen obtenidas exitosamente", preguntas));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Pregunta>> obtenerPorId(@PathVariable Long id) {
        Pregunta pregunta = preguntaService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Pregunta obtenida exitosamente", pregunta));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Pregunta>> crear(@RequestBody Pregunta pregunta) {
        Pregunta creada = preguntaService.crearPregunta(pregunta);
        return ResponseEntity.ok(new ApiResponse<>(true, "Pregunta creada exitosamente", creada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Pregunta>> actualizar(@PathVariable Long id, @RequestBody Pregunta pregunta) {
        Pregunta actualizada = preguntaService.actualizarPregunta(id, pregunta);
        return ResponseEntity.ok(new ApiResponse<>(true, "Pregunta actualizada exitosamente", actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        preguntaService.eliminarPregunta(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Pregunta eliminada exitosamente"));
    }
}
