package com.vogli.backend.controller;

import com.vogli.backend.dto.LoginRequest;
import com.vogli.backend.dto.LoginResponse;
import com.vogli.backend.dto.UsuarioResponse;
import com.vogli.backend.model.Usuario;
import com.vogli.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody Usuario usuario) {
        Usuario usuarioRegistrado = authService.registrar(usuario);
        UsuarioResponse respuesta = new UsuarioResponse(
                usuarioRegistrado.getId(),
                usuarioRegistrado.getNombres(),
                usuarioRegistrado.getApellidos(),
                usuarioRegistrado.getEmail(),
                usuarioRegistrado.getRol()
        );
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }


}