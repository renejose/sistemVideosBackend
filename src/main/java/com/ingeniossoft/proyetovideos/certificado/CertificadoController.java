package com.ingeniossoft.proyetovideos.certificado;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/certificados")
public class CertificadoController {

    @Autowired
    private CertificadoService certificadoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Certificado>>> obtenerTodos() {
        List<Certificado> certificados = certificadoService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Certificados obtenidos exitosamente", certificados));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<ApiResponse<List<Certificado>>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        List<Certificado> certificados = certificadoService.obtenerPorUsuario(usuarioId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Certificados del usuario obtenidos exitosamente", certificados));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Certificado>> obtenerPorId(@PathVariable Long id) {
        Certificado certificado = certificadoService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Certificado obtenido exitosamente", certificado));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Certificado>> crear(@RequestBody Certificado certificado) {
        Certificado creado = certificadoService.crearCertificado(certificado);
        return ResponseEntity.ok(new ApiResponse<>(true, "Certificado creado exitosamente", creado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        certificadoService.eliminarCertificado(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Certificado eliminado exitosamente"));
    }
}
