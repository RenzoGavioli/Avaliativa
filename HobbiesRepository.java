package com.sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistemaLogin.Entity.Hobbies;

public interface HobbiesRepository extends JpaRepository<Hobbies, Long> {
	
}
