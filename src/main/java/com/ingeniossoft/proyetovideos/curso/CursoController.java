package com.ingeniossoft.proyetovideos.curso;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController { // Wait, CategoriaController or CursoController? Let's use CursoController!

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Curso>>> obtenerTodos() {
        List<Curso> cursos = cursoService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Cursos obtenidos exitosamente", cursos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Curso>> obtenerPorId(@PathVariable Long id) {
        Curso curso = cursoService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Curso obtenido exitosamente", curso));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Curso>> crear(@RequestBody Curso curso) {
        Curso creado = cursoService.crearCurso(curso);
        return ResponseEntity.ok(new ApiResponse<>(true, "Curso creado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Curso>> actualizar(@PathVariable Long id, @RequestBody Curso curso) {
        Curso actualizado = cursoService.actualizarCurso(id, curso);
        return ResponseEntity.ok(new ApiResponse<>(true, "Curso actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Curso eliminado exitosamente"));
    }
}
