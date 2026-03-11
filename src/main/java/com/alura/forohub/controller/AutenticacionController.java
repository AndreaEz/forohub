package com.alura.forohub.controller;

import com.alura.forohub.domain.usuario.DatosAutenticacionUsuario;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.infra.security.DatosJWTToken;
import com.alura.forohub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity realizarLogin(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        // 1. Creamos el token con las credenciales de Andrea
        var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.clave());

        // 2. El manager verifica que el usuario exista en la DB y la clave coincida
        var usuarioAutenticado = authenticationManager.authenticate(authenticationToken);

        // 3. Generamos el JWT usando el usuario que acabamos de autenticar
        var JWTtoken = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

        // 4. Devolvemos el token envuelto en nuestro Record DatosJWTToken
        return ResponseEntity.ok(new DatosJWTToken(JWTtoken));
    }
}