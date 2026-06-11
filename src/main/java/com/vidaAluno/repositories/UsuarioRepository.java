package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Usuario;

public interface UsuarioRepository extends JpaRepository <Usuario, Long>{
	Usuario findByEmail(String email);

}