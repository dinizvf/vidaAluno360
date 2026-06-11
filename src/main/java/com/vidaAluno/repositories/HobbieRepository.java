package com.vidaAluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.entities.Hobbie;

public interface HobbieRepository extends JpaRepository <Hobbie, Long>{

}