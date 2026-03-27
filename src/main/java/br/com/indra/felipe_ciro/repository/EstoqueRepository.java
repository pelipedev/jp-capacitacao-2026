package br.com.indra.felipe_ciro.repository;

import br.com.indra.felipe_ciro.model.TransacaoEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstoqueRepository extends JpaRepository<TransacaoEstoque, Long> {
    List<TransacaoEstoque> findByProdutoId(Long produtoId);
}