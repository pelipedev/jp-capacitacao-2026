package br.com.indra.felipe_ciro.service;

import br.com.indra.felipe_ciro.model.HistoricoPreco;
import br.com.indra.felipe_ciro.model.Produtos;
import br.com.indra.felipe_ciro.repository.HistoricoPrecoRepository;
import br.com.indra.felipe_ciro.repository.ProdutosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutosService {

    private final ProdutosRepository produtosRepository;
    private final HistoricoPrecoRepository historicoPrecoRepository;

    public List<Produtos> getAll() {
        //retornar apenas produtos ATIVOS
        return produtosRepository.findByAtivoTrue();
    }

    public Produtos createdProduto(Produtos produto) {
        //produto ativo na criação
        produto.setAtivo(true);
        return produtosRepository.save(produto);
    }

    public Produtos atualiza(Produtos produto) {
        return produtosRepository.save(produto);
    }

    //delete lógico
    public void deletarProduto(Long id) {
        Produtos produto = getById(id);
        produto.setAtivo(false);
        produtosRepository.save(produto);
    }

    public Produtos getById(Long id) {
        //proteção contra crash
        return produtosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produtos> buscarPorNome(String nome) {
        return produtosRepository.findByNomeContainingIgnoreCaseAndAtivoTrue(nome);
    }

    public List<Produtos> buscarPorCategoria(Long categoriaId) {
        return produtosRepository.findByCategoriaIdAndAtivoTrue(categoriaId);
    }

    public Produtos atualizaPreco(Long id, BigDecimal preco) {
        Produtos produto = getById(id);

        //salva valor antigo e posteriormente realiza a atualização
        BigDecimal precoAntigo = produto.getPreco();
        produto.setPreco(preco);

        //cria histórico
        HistoricoPreco historico = new HistoricoPreco();
        historico.setPrecoAntigo(precoAntigo);
        historico.setProdutos(produto);
        historico.setPrecoNovo(preco);

        historicoPrecoRepository.save(historico);
        return produtosRepository.save(produto); //save and flush nao usado
    }
}
