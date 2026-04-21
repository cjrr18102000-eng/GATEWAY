package com.mx.GATEWAY.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService; 
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.User; 
import org.springframework.stereotype.Service;

import com.mx.GATEWAY.entity.Usuario;
import com.mx.GATEWAY.repository.IUsuarioRepositry;

@Service
public class UserDetailServiceImp implements UserDetailsService { 

    private final IUsuarioRepositry repository;

    public UserDetailServiceImp(IUsuarioRepositry repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.getRol().name())
                .build();
    }
}