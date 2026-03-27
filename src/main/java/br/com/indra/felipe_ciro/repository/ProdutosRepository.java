package br.com.indra.felipe_ciro.repository;

import br.com.indra.felipe_ciro.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

    List<Produtos> findByAtivoTrue();
    // busca por nome, case insensitive, apenas produtos ativos
    List<Produtos> findByNomeContainingIgnoreCaseAndAtivoTrue(String nome);

    //busca por categoria
    List<Produtos> findByCategoriaIdAndAtivoTrue(Long categoriaId);

}
