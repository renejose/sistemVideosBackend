package com.ingeniossoft.proyetovideos.leccion;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lecciones")
public class LeccionController {

    @Autowired
    private LeccionService leccionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Leccion>>> obtenerTodos() {
        List<Leccion> lecciones = leccionService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Lecciones obtenidas exitosamente", lecciones));
    }

    @GetMapping("/modulo/{moduloId}")
    public ResponseEntity<ApiResponse<List<Leccion>>> obtenerPorModulo(@PathVariable Long moduloId) {
        List<Leccion> lecciones = leccionService.obtenerPorModulo(moduloId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lecciones de módulo obtenidas exitosamente", lecciones));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Leccion>> obtenerPorId(@PathVariable Long id) {
        Leccion leccion = leccionService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lección obtenida exitosamente", leccion));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Leccion>> crear(@RequestBody Leccion leccion) {
        Leccion creada = leccionService.crearLeccion(leccion);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lección creada exitosamente", creada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Leccion>> actualizar(@PathVariable Long id, @RequestBody Leccion leccion) {
        Leccion actualizada = leccionService.actualizarLeccion(id, leccion);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lección actualizada exitosamente", actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        leccionService.eliminarLeccion(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lección eliminada exitosamente"));
    }
}
