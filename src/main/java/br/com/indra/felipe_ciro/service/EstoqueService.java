package br.com.indra.felipe_ciro.service;

import br.com.indra.felipe_ciro.model.Produtos;
import br.com.indra.felipe_ciro.model.TipoTransacao;
import br.com.indra.felipe_ciro.model.TransacaoEstoque;
import br.com.indra.felipe_ciro.repository.EstoqueRepository;
import br.com.indra.felipe_ciro.repository.ProdutosRepository;
import br.com.indra.felipe_ciro.service.dto.TransacaoEstoqueDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EstoqueService {

    private final EstoqueRepository estoqueRepository;
    private final ProdutosRepository produtosRepository;

    public Integer getEstoqueAtual(Long produtoId) {
        Produtos produto = produtosRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return produto.getQuantidadeEstoque();
    }

    public List<TransacaoEstoqueDTO> getHistorico(Long produtoId) {
        return estoqueRepository.findByProdutoId(produtoId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public TransacaoEstoqueDTO adicionarEstoque(Long produtoId, Integer quantidade) {
        Produtos produto = produtosRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);

        //ALERTA de estoque baixo
        if (produto.getQuantidadeEstoque() <= produto.getEstoqueMinimo()) {
            produto.setAlertaEstoqueBaixo(true);
        } else {
            produto.setAlertaEstoqueBaixo(false);
        }



        produtosRepository.save(produto);

        TransacaoEstoque transacao = new TransacaoEstoque();
        transacao.setProduto(produto);
        transacao.setDelta(quantidade);
        transacao.setTipo(TipoTransacao.ENTRADA);
        transacao.setDataTransacao(LocalDateTime.now());

        TransacaoEstoque salva = estoqueRepository.save(transacao);
        return toDTO(salva);
    }

    public TransacaoEstoqueDTO removerEstoque(Long produtoId, Integer quantidade) {
        Produtos produto = produtosRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if (produto.getQuantidadeEstoque() < quantidade) {
            throw new RuntimeException("Não há estoque suficiente");
        }

        produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);

        if (produto.getQuantidadeEstoque() <= produto.getEstoqueMinimo()) {
            produto.setAlertaEstoqueBaixo(true);
        } else {
            produto.setAlertaEstoqueBaixo(false);
        }

        produtosRepository.save(produto);

        TransacaoEstoque transacao = new TransacaoEstoque();
        transacao.setProduto(produto);
        transacao.setDelta(-quantidade); //delta negativo na saída
        transacao.setTipo(TipoTransacao.SAIDA);
        transacao.setDataTransacao(LocalDateTime.now());

        TransacaoEstoque salva = estoqueRepository.save(transacao);
        return toDTO(salva);
    }

    public TransacaoEstoqueDTO devolverEstoque(Long produtoId, Integer quantidade) {
        Produtos produto = produtosRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto nao encontrado"));

        produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);

        if (produto.getQuantidadeEstoque() <= produto.getEstoqueMinimo()) {
            produto.setAlertaEstoqueBaixo(true);
        } else {
            produto.setAlertaEstoqueBaixo(false);
        }

        produtosRepository.save(produto);

        TransacaoEstoque transacao = new TransacaoEstoque();
        transacao.setProduto(produto);
        transacao.setDelta(quantidade);
        transacao.setTipo(TipoTransacao.DEVOLUCAO); //SALVA COMO DEVOLUCAO
        transacao.setDataTransacao(LocalDateTime.now());

        TransacaoEstoque salva = estoqueRepository.save(transacao);
        return toDTO(salva);
    }

    public TransacaoEstoqueDTO ajustarEstoque(Long produtoId, Integer novaQuantidade) {
        Produtos produto = produtosRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if (novaQuantidade < 0) {
            throw new RuntimeException("Quantidade de estoque inválida (negativa)");
        }

        int delta = novaQuantidade - produto.getQuantidadeEstoque();
        produto.setQuantidadeEstoque(novaQuantidade);

        if (produto.getQuantidadeEstoque() <= produto.getEstoqueMinimo()) {
            produto.setAlertaEstoqueBaixo(true);
        } else {
            produto.setAlertaEstoqueBaixo(false);
        }

        produtosRepository.save(produto);

        TransacaoEstoque transacao = new TransacaoEstoque();
        transacao.setProduto(produto);
        transacao.setDelta(delta);
        transacao.setTipo(TipoTransacao.AJUSTE);
        transacao.setDataTransacao(LocalDateTime.now());

        TransacaoEstoque salva = estoqueRepository.save(transacao);
        return toDTO(salva);
    }

    private TransacaoEstoqueDTO toDTO(TransacaoEstoque t) {
        TransacaoEstoqueDTO dto = new TransacaoEstoqueDTO();
        dto.setId(t.getId());
        dto.setProdutoId(t.getProduto().getId());
        dto.setNomeProduto(t.getProduto().getNome());
        dto.setQuantidade(Math.abs(t.getDelta())); //delta - entradas e saidas, math.abs seria é operação de módulo
        dto.setTipo(t.getTipo());
        dto.setDataTransacao(t.getDataTransacao());
        return dto;
    }

}
