package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Pessoa;

public interface PessoaRepository extends JpaRepository <Pessoa, Long>{

}