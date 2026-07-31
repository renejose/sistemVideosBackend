package com.ingeniossoft.proyetovideos.auth;

import com.ingeniossoft.proyetovideos.common.response.ApiResponse;
import com.ingeniossoft.proyetovideos.usuario.Usuario;
import com.ingeniossoft.proyetovideos.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(loginRequest.getEmail());
        if (usuarioOpt.isEmpty() || !usuarioOpt.get().getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(false, "Credenciales incorrectas"));
        }
        
        Usuario usuario = usuarioOpt.get();
        // Generamos un token mock simple
        String mockToken = "mock-jwt-token-for-user-" + usuario.getId();
        LoginResponse response = new LoginResponse(mockToken, usuario);
        return ResponseEntity.ok(new ApiResponse<>(true, "Login exitoso", response));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Usuario>> register(@RequestBody Usuario usuario) {
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, "El correo electrónico ya está registrado"));
        }
        if (usuario.getRol() == null || usuario.getRol().isEmpty()) {
            usuario.setRol("ESTUDIANTE");
        }
        Usuario guardado = usuarioRepository.save(usuario);
        return ResponseEntity.ok(new ApiResponse<>(true, "Usuario registrado exitosamente", guardado));
    }
}
