package com.ingeniossoft.proyetovideos.examen;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/examenes")
public class ExamenController {

    @Autowired
    private ExamenService examenService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Examen>>> obtenerTodos() {
        List<Examen> examenes = examenService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Exámenes obtenidos exitosamente", examenes));
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<ApiResponse<List<Examen>>> obtenerPorCurso(@PathVariable Long cursoId) {
        List<Examen> examenes = examenService.obtenerPorCurso(cursoId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Exámenes del curso obtenidos exitosamente", examenes));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Examen>> obtenerPorId(@PathVariable Long id) {
        Examen examen = examenService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Examen obtenido exitosamente", examen));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Examen>> crear(@RequestBody Examen examen) {
        Examen creado = examenService.crearExamen(examen);
        return ResponseEntity.ok(new ApiResponse<>(true, "Examen creado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Examen>> actualizar(@PathVariable Long id, @RequestBody Examen examen) {
        Examen actualizado = examenService.actualizarExamen(id, examen);
        return ResponseEntity.ok(new ApiResponse<>(true, "Examen actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        examenService.eliminarExamen(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Examen eliminado exitosamente"));
    }
}
