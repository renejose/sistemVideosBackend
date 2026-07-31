package com.ingeniossoft.proyetovideos.modulo;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modulos")
public class ModuloController {

    @Autowired
    private ModuloService moduloService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Modulo>>> obtenerTodos() {
        List<Modulo> modulos = moduloService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Módulos obtenidos exitosamente", modulos));
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<ApiResponse<List<Modulo>>> obtenerPorCurso(@PathVariable Long cursoId) {
        List<Modulo> modulos = moduloService.obtenerPorCurso(cursoId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Módulos de curso obtenidos exitosamente", modulos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Modulo>> obtenerPorId(@PathVariable Long id) {
        Modulo modulo = moduloService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Módulo obtenido exitosamente", modulo));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Modulo>> crear(@RequestBody Modulo modulo) {
        Modulo creado = moduloService.crearModulo(modulo);
        return ResponseEntity.ok(new ApiResponse<>(true, "Módulo creado exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Modulo>> actualizar(@PathVariable Long id, @RequestBody Modulo modulo) {
        Modulo actualizado = moduloService.actualizarModulo(id, modulo);
        return ResponseEntity.ok(new ApiResponse<>(true, "Módulo actualizado exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        moduloService.eliminarModulo(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Módulo eliminado exitosamente"));
    }
}
