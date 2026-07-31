package com.ingeniossoft.proyetovideos.categoria;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Categoria>>> obtenerTodos() {
        List<Categoria> categorias = categoriaService.obtenerTodos();
        return ResponseEntity.ok(new ApiResponse<>(true, "Categorías obtenidas exitosamente", categorias));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Categoria>> obtenerPorId(@PathVariable Long id) {
        Categoria categoria = categoriaService.obtenerPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Categoría obtenida exitosamente", categoria));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Categoria>> crear(@RequestBody Categoria categoria) {
        Categoria creado = categoriaService.crearCategoria(categoria);
        return ResponseEntity.ok(new ApiResponse<>(true, "Categoría creada exitosamente", creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Categoria>> actualizar(@PathVariable Long id, @RequestBody Categoria categoria) {
        Categoria actualizado = categoriaService.actualizarCategoria(id, categoria);
        return ResponseEntity.ok(new ApiResponse<>(true, "Categoría actualizada exitosamente", actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        categoriaService.eliminarCategoria(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Categoría eliminada exitosamente"));
    }
}
