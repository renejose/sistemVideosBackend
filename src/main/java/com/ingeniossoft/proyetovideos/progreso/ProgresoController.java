package com.ingeniossoft.proyetovideos.progreso;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/progresos")
public class ProgresoController {

    @Autowired
    private ProgresoService progresoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Progreso>>> obtenerTodos() {
        List<Progreso> progresos = progresoService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Progresos obtenidos exitosamente", progresos));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<ApiResponse<List<Progreso>>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        List<Progreso> progresos = progresoService.obtenerPorUsuario(usuarioId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Progresos del usuario obtenidos exitosamente", progresos));
    }

    @GetMapping("/usuario/{usuarioId}/leccion/{leccionId}")
    public ResponseEntity<ApiResponse<Progreso>> obtenerPorUsuarioYLeccion(
            @PathVariable Long usuarioId, @PathVariable Long leccionId) {
        Progreso progreso = progresoService.obtenerPorUsuarioYLeccion(usuarioId, leccionId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Progreso obtenido exitosamente", progreso));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Progreso>> registrar(@RequestBody Progreso progreso) {
        Progreso creado = progresoService.registrarProgreso(progreso);
        return ResponseEntity.ok(new ApiResponse<>(true, "Progreso registrado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Progreso>> actualizar(@PathVariable Long id, @RequestBody Progreso progreso) {
        Progreso actualizado = progresoService.actualizarProgreso(id, progreso);
        return ResponseEntity.ok(new ApiResponse<>(true, "Progreso actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        progresoService.eliminarProgreso(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Progreso eliminado exitosamente"));
    }
}
