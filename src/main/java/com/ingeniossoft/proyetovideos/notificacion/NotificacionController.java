package com.ingeniossoft.proyetovideos.notificacion;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionService notificacionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Notificacion>>> obtenerTodos() {
        List<Notificacion> notificaciones = notificacionService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Notificaciones obtenidas exitosamente", notificaciones));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<ApiResponse<List<Notificacion>>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        List<Notificacion> notificaciones = notificacionService.obtenerPorUsuario(usuarioId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Notificaciones de usuario obtenidas exitosamente", notificaciones));
    }

    @GetMapping("/usuario/{usuarioId}/no-leidas")
    public ResponseEntity<ApiResponse<List<Notificacion>>> obtenerNoLeidasPorUsuario(@PathVariable Long usuarioId) {
        List<Notificacion> notificaciones = notificacionService.obtenerNoLeidasPorUsuario(usuarioId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Notificaciones no leídas obtenidas exitosamente", notificaciones));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Notificacion>> crear(@RequestBody Notificacion notificacion) {
        Notificacion creada = notificacionService.crearNotificacion(notificacion);
        return ResponseEntity.ok(new ApiResponse<>(true, "Notificación creada exitosamente", creada));
    }

    @PatchMapping("/{id}/leer")
    public ResponseEntity<ApiResponse<Notificacion>> marcarComoLeida(@PathVariable Long id) {
        Notificacion actualizada = notificacionService.marcarComoLeida(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Notificación marcada como leída exitosamente", actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        notificacionService.eliminarNotificacion(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Notificación eliminada exitosamente"));
    }
}
