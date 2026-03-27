package br.com.indra.felipe_ciro.service;

import br.com.indra.felipe_ciro.model.HistoricoPreco;
import br.com.indra.felipe_ciro.model.Produtos;
import br.com.indra.felipe_ciro.repository.HistoricoPrecoRepository;
import br.com.indra.felipe_ciro.service.dto.HistoricoProdutoDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class HistoricoService {

    private final HistoricoPrecoRepository historicoPrecoRepository;

    public List<HistoricoProdutoDTO> getHistoricoByProdutoId(Long produtoId) {
        log.info("Buscando histórico de produtoId={}", produtoId);

        Set<HistoricoPreco> historicoPrecos = historicoPrecoRepository.findByProdutosId(produtoId);

        if (historicoPrecos.isEmpty()) {
            log.warn("Nenhum histórico de produtoId={} encontrado", produtoId);
            return new java.util.ArrayList<>();
        }

        List<HistoricoProdutoDTO> result = new java.util.ArrayList<>();

        for (HistoricoPreco h : historicoPrecos) {
            log.debug("mapeando HistoricoPreco id={} para DTO", h.getId());

            String nomeProduto = null;

            if (h.getProdutos() != null) {
                nomeProduto = h.getProdutos().getNome();
            } else {
                log.warn("HistoricoPreco id={} não possui nenhum produto relacionado a ele", h.getId());
            }

            HistoricoProdutoDTO dto = new HistoricoProdutoDTO();
            dto.setId(h.getId());
            dto.setProduto(nomeProduto);
            dto.setPrecoAntigo(h.getPrecoAntigo());
            dto.setPrecoNovo(h.getPrecoNovo());
            dto.setDataRegistro(h.getDataAlteracao());

            result.add(dto);
        }

        log.info("Histórico encontrado: {} registro(s) para produtoId={}", result.size(), produtoId);
        return result;
    }
}