package com.sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistemaLogin.Entity.Aluno;

public interface AlunosRepository extends JpaRepository<Aluno, Long> {

}
