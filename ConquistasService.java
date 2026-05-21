package com.sistemaLogin.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.sistemaLogin.Entity.Conquistas;
import com.sistemaLogin.Repository.ConquistasRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
	public class ConquistasService {

	
	private final ConquistasRepository repository;
	
	public Conquistas cadastrar(Conquistas conquistas) {
		return repository.save(conquistas);
	}
	public List<Conquistas> listar() {
		return repository.findAll();
		
	}
	public Conquistas buscarPorId(Long id) {
		return repository.findById(id).
				orElseThrow(() -> new RuntimeException("Conquistas não encontradas"));
		
	}
	
	public Conquistas atualizar (Long id, Conquistas conquistas) {
		
		Conquistas conquistasExistente = buscarPorId(id);
		
		conquistasExistente.setTitulo(conquistas.getTitulo());
		conquistasExistente.setDescricao(conquistas.getDescricao());
		conquistasExistente.setDataConquista(conquistas.getDataConquista());
		conquistasExistente.setCategoria(conquistas.getCategoria());
		conquistasExistente.setPontuacao(conquistas.getPontuacao());
		conquistasExistente.setNivel(conquistas.getNivel());
		
		return repository.save(conquistasExistente);
	}
	public void deletar(Long id) {
		Conquistas conquistas = buscarPorId(id);
		
		repository.delete(conquistas);
		
		}	
	}
	
	