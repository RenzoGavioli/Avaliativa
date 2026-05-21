package com.sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistemaLogin.Entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas, Long> {
}