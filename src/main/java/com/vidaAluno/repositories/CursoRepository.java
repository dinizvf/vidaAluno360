package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Curso;

public interface CursoRepository extends JpaRepository <Curso, Long>{

}