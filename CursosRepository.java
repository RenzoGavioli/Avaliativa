package com.sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistemaLogin.Entity.Cursos;

public interface CursosRepository extends JpaRepository<Cursos, Long> {
	
}
