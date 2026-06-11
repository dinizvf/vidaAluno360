package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Evento;

public interface EventoRepository extends JpaRepository <Evento, Long>{

}