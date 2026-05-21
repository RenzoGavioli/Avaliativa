package com.sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistemaLogin.Entity.Eventos;

public interface EventosRepository extends JpaRepository<Eventos, Long> {
	
}
