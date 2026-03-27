package br.com.indra.felipe_ciro.repository;

import br.com.indra.felipe_ciro.model.HistoricoPreco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;
import java.util.UUID;

@Repository
public interface HistoricoPrecoRepository extends JpaRepository<HistoricoPreco, UUID> {
    Set<HistoricoPreco> findByProdutosId(Long produtoId);
}
