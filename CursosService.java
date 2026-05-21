package com.sistemaLogin.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.sistemaLogin.Entity.Cursos;
import com.sistemaLogin.Repository.CursosRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
	public class CursosService {

	
	private final CursosRepository repository;
	
	public Cursos cadastrar(Cursos cursos) {
		return repository.save(cursos);
	}
	public List<Cursos> listar() {
		return repository.findAll();
		
	}
	public Cursos buscarPorId(Long id) {
		return repository.findById(id).
				orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
		
	}
	
	public Cursos atualizar (Long id, Cursos cursos) {
		
		Cursos cursosExistente = buscarPorId(id);
		
		cursosExistente.setNome(cursos.getNome());
		cursosExistente.setInstituicao(cursos.getInstituicao());
		cursosExistente.setCargaHoraria(cursos.getCargaHoraria());
		cursosExistente.setArea(cursos.getArea());
		cursosExistente.setNivel(cursos.getNivel());
		cursosExistente.setStatus(cursos.getStatus());
		
		return repository.save(cursosExistente);
	}
	public void deletar(Long id) {
		Cursos cursos = buscarPorId(id);
		
		repository.delete(cursos);
		
		}	
	}