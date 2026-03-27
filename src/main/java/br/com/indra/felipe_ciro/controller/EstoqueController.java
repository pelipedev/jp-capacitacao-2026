package br.com.indra.felipe_ciro.controller;

import br.com.indra.felipe_ciro.service.EstoqueService;
import br.com.indra.felipe_ciro.service.dto.TransacaoEstoqueDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "Estoque", description = "Endpoints para gerenciamento do inventário")
@RequestMapping("/inventory")
public class EstoqueController {

    private final EstoqueService estoqueService;

    @Operation(summary = "Consultar estoque atual")
    @GetMapping("/{produtoId}")
    public ResponseEntity<Integer> getEstoque(@PathVariable Long produtoId) {
        log.info("RECEBIDO: Consultar estoque do produto ID {}", produtoId);
        return ResponseEntity.ok(estoqueService.getEstoqueAtual(produtoId));
    }

    @Operation(summary = "Consultar histórico de transações")
    @GetMapping("/{produtoId}/historico")
    public ResponseEntity<List<TransacaoEstoqueDTO>> getHistorico(@PathVariable Long produtoId) {
        log.info("RECEBIDO: Consultar histórico de estoque produto ID {}", produtoId);
        return ResponseEntity.ok(estoqueService.getHistorico(produtoId));
    }

    @Operation(summary = "Adicionar estoque (entrada)")
    @PostMapping("/{produtoId}/add")
    public ResponseEntity<TransacaoEstoqueDTO> adicionar(
            @PathVariable Long produtoId,
            @RequestParam Integer quantidade) {
        log.info("RECEBIDO: Adicionar {} unidades ao estoque do produto ID {}", quantidade, produtoId);
        return ResponseEntity.ok(estoqueService.adicionarEstoque(produtoId, quantidade));
    }

    @Operation(summary = "Remover estoque (venda, saida)")
    @PostMapping("/{produtoId}/remove")
    public ResponseEntity<TransacaoEstoqueDTO> remover(
            @PathVariable Long produtoId,
            @RequestParam Integer quantidade) {
        log.info("RECEBIDO: Remover {} produtos do estoque, produto ID {}", quantidade, produtoId);
        return ResponseEntity.ok(estoqueService.removerEstoque(produtoId, quantidade));
    }

    @Operation(summary = "Devolver estoque (conta como entrada)")
    @PostMapping("/{produtoId}/devolucao")
    public ResponseEntity<TransacaoEstoqueDTO> devolver(
            @PathVariable Long produtoId,
            @RequestParam Integer quantidade) {
        log.info("RECEBIDO: DEVOLUÇÃO {} produtos do estoque, produto ID {}", quantidade, produtoId);
        return ResponseEntity.ok(estoqueService.devolverEstoque(produtoId, quantidade));
    }

    @Operation(summary = "AJUSTE estoque (SET valor)")
    @PostMapping("/{produtoId}/ajuste")
    public ResponseEntity<TransacaoEstoqueDTO> ajustar(
            @PathVariable Long produtoId,
            @RequestParam Integer novaQuantidade) {
        return ResponseEntity.ok(estoqueService.ajustarEstoque(produtoId, novaQuantidade));
    }
}
