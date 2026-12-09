package br.com.senai.manutencao.repository;

import br.com.senai.manutencao.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
}
