package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Tarefa;

public interface TarefaRepository extends JpaRepository <Tarefa, Long>{

}