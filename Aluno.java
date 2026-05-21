package com.sistemaLogin.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;

@Data
@Entity
public class Aluno {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	private String nome;
	
	private Integer Idade;
	
	private String email;
	
	private String senha;
	
	private String turma;
	
	private String status;
	
	private String telefone;

}
