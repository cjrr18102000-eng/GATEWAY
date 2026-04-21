package com.mx.GATEWAY.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mx.GATEWAY.entity.Usuario;
import com.mx.GATEWAY.service.UsuarioService;

@RestController
@RequestMapping("usuarios")
public class UsuariosController {
	

    private final UsuarioService service;

    public UsuariosController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("registro")
    public ResponseEntity<Usuario> registrar(@RequestBody Usuario usuario){
        return ResponseEntity.status(201).body(service.registrar(usuario));
    }

}
