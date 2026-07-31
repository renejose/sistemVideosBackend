package com.ingeniossoft.proyetovideos.instructor;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/instructores")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> obtenerTodos() {
        List<Instructor> instructores = instructorService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructores obtenidos exitosamente", instructores));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> obtenerPorId(@PathVariable Long id) {
        Instructor instructor = instructorService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor obtenido exitosamente", instructor));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> crear(@RequestBody Instructor instructor) {
        Instructor creado = instructorService.crearInstructor(instructor);
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor creado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> actualizar(@PathVariable Long id, @RequestBody Instructor instructor) {
        Instructor actualizado = instructorService.actualizarInstructor(id, instructor);
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        instructorService.eliminarInstructor(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor eliminado exitosamente"));
    }
}
