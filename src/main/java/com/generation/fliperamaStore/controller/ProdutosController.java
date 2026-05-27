package com.generation.fliperamaStore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.generation.fliperamaStore.model.Produtos;
import com.generation.fliperamaStore.repository.CategoriaRepository;
import com.generation.fliperamaStore.repository.ProdutosRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutosController {
	
	@Autowired
	private ProdutosRepository produtosRepository;
	
	@Autowired
	private CategoriaRepository categoriaRepository;
	
	@GetMapping
	public ResponseEntity<List<Produtos>> listarTodos(){
		return ResponseEntity.ok(produtosRepository.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Produtos> listarPorId(@PathVariable Long id){
		return produtosRepository.findById(id)
				.map(resp -> ResponseEntity.ok(resp))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}
	
	@GetMapping("nomeJogo/{nomeJogo}")
	public ResponseEntity<List<Produtos>> listarPorNome (@PathVariable String nomeJogo){
		return ResponseEntity.ok(produtosRepository
				.findByNomeJogoContainingIgnoreCase(nomeJogo));
	}
	
	@PostMapping
	public ResponseEntity<Produtos> cadastrarJogo (@Valid @RequestBody Produtos produtos){
		
		if(categoriaRepository.existsById(produtos.getCategoria().getId())) {
			
			produtos.setId(null);
			
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(produtosRepository.save(produtos));
		}
		
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria não existe!", null); 
	}
	
	@PutMapping
	public ResponseEntity<Produtos> editarJogo (@Valid @RequestBody Produtos produtos){
		
		if(produtosRepository.existsById(produtos.getId())) {
			
			if(categoriaRepository.existsById(produtos.getCategoria().getId())) {
				return ResponseEntity.status(HttpStatus.OK)
						.body(produtosRepository.save(produtos));
			}
			
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria não existe!", null);
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{id}")
	public void deletarJogo (@PathVariable Long id) {
		Optional<Produtos> produtos = produtosRepository.findById(id);
		
		if(produtos.isEmpty()) {
			
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		
		produtosRepository.deleteById(id);
	}

}


























