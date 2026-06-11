package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Aluno;

public interface AlunoRepository extends JpaRepository <Aluno, Long>{

}