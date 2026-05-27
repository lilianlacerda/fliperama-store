package com.generation.fliperamaStore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.fliperamaStore.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
	
	public List<Categoria> FindAllByNomeCategoriaContainingIgnoreCase (String nomeCategoria);
}
