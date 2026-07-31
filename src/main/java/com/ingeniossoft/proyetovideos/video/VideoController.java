package com.ingeniossoft.proyetovideos.video;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Video>>> obtenerTodos() {
        List<Video> videos = videoService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Videos obtenidos exitosamente", videos));
    }

    @GetMapping("/leccion/{leccionId}")
    public ResponseEntity<ApiResponse<Video>> obtenerPorLeccion(@PathVariable Long leccionId) {
        Video video = videoService.obtenerPorLeccion(leccionId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Video de lección obtenido exitosamente", video));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Video>> obtenerPorId(@PathVariable Long id) {
        Video video = videoService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Video obtenido exitosamente", video));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Video>> crear(@RequestBody Video video) {
        Video creado = videoService.crearVideo(video);
        return ResponseEntity.ok(new ApiResponse<>(true, "Video creado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Video>> actualizar(@PathVariable Long id, @RequestBody Video video) {
        Video actualizado = videoService.actualizarVideo(id, video);
        return ResponseEntity.ok(new ApiResponse<>(true, "Video actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        videoService.eliminarVideo(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Video eliminado exitosamente"));
    }
}
