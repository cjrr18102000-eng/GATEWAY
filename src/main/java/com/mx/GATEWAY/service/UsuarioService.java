	package com.mx.GATEWAY.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mx.GATEWAY.entity.Rol;
import com.mx.GATEWAY.entity.Usuario;
import com.mx.GATEWAY.repository.IUsuarioRepositry;

@Service
public class UsuarioService {
	  private final IUsuarioRepositry repository;
	    private final PasswordEncoder encoder;

	    public UsuarioService(IUsuarioRepositry repository, PasswordEncoder encoder) {
	        this.repository = repository;
	        this.encoder = encoder;
	    }

	    public Usuario registrar(Usuario usuario) {
	        usuario.setPassword(encoder.encode(usuario.getPassword()));

	        if(usuario.getRol() == null) {
	            usuario.setRol(Rol.USER);
	        }

	        return repository.save(usuario);
	    }

}
