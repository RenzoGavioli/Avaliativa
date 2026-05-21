package com.sistemaLogin.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;

@Data
@Entity
public class Hobbies {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	
	private String categoria;
	
	private String plataforma;
	
	private String tempoSemanal;
	
	private String nivelHabilidade;
	
	private String status;
	
}