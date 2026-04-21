package com.mx.GATEWAY.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.GATEWAY.entity.Usuario;

public interface IUsuarioRepositry extends JpaRepository<Usuario, Integer> {

	Optional<Usuario> findByUsername(String username);
}
