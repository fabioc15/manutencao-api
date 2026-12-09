package br.com.senai.manutencao.repository;

import br.com.senai.manutencao.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
