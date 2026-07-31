package com.ingeniossoft.proyetovideos.comentario;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
public class ComentarioController {

    @Autowired
    private ComentarioService comentarioService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Comentario>>> obtenerTodos() {
        List<Comentario> comentarios = comentarioService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Comentarios obtenidos exitosamente", comentarios));
    }

    @GetMapping("/leccion/{leccionId}")
    public ResponseEntity<ApiResponse<List<Comentario>>> obtenerPorLeccion(@PathVariable Long leccionId) {
        List<Comentario> comentarios = comentarioService.obtenerPorLeccion(leccionId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comentarios de la lección obtenidos exitosamente", comentarios));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Comentario>> obtenerPorId(@PathVariable Long id) {
        Comentario comentario = comentarioService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comentario obtenido exitosamente", comentario));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Comentario>> crear(@RequestBody Comentario comentario) {
        Comentario creado = comentarioService.crearComentario(comentario);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comentario creado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Comentario>> actualizar(@PathVariable Long id, @RequestBody Comentario comentario) {
        Comentario actualizado = comentarioService.actualizarComentario(id, comentario);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comentario actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        comentarioService.eliminarComentario(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comentario eliminado exitosamente"));
    }
}
