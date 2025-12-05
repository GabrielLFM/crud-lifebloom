package com.life.bloom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.life.bloom.entities.Administrador;


@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {
	
	Administrador findByEmail(String email);


}
