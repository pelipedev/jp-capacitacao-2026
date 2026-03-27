package br.com.indra.felipe_ciro.controller;

import br.com.indra.felipe_ciro.model.Produtos;
import br.com.indra.felipe_ciro.service.ProdutosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "Produtos", description = "Endpoints para gerenciamento de produtos")
@RequestMapping("/produtos")
public class ProdutosController {

    private final ProdutosService produtosService;

    //C
    @Operation(description = "Endpoint para criar um novo produto", summary = "Criação de produto")
    @PostMapping("/cria")
    public ResponseEntity<Produtos> criarProduto(@RequestBody Produtos produto){
        log.info("RECEBIDO: Criar novo produto com nome '{}'", produto.getNome());
        Produtos novoProduto = produtosService.createdProduto(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }

    //R
    @Operation(summary = "Listar produtos ativos")
    @GetMapping
    public ResponseEntity<List<Produtos>> getAll(){
        log.info("RECEBIDO: Listar todos os produtos ativos");
        return ResponseEntity.ok(produtosService.getAll());
    }

    @Operation(summary = "Buscar produto por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Produtos> getById(@PathVariable Long id){
        log.info("RECEBIDO: Buscar produto por ID {}", id);
        return ResponseEntity.ok(produtosService.getById(id));
    }

    // IMPLEMENTAÇÃO DA BUSCA POR NOME OU CATEGORIA
    @Operation(summary = "Buscar produtos", description = "Busca por nome ou por categoria")
    @GetMapping("/busca")
    public ResponseEntity<List<Produtos>> buscar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId) {

        if (nome != null) {
            return ResponseEntity.ok(produtosService.buscarPorNome(nome));
        }

        if (categoriaId != null) {
            return ResponseEntity.ok(produtosService.buscarPorCategoria(categoriaId));
        }

        return ResponseEntity.ok(produtosService.getAll());
    }

    //U
    @Operation(summary = "Atualizar dados do produto")
    @PutMapping("/atualiza")
    public ResponseEntity<Produtos> atualizarProduto(@RequestParam Long id,
                                                     @RequestBody Produtos produto){
        log.info("RECEBIDO: Atualizar dados do produto ID {}", id);
        return ResponseEntity.ok(produtosService.atualiza(produto));
    }

    @Operation(summary = "Atualizar preço do produto")
    @PatchMapping("/atualiza-preco/{id}")
    public ResponseEntity<Produtos> atualizarProdutoParcial(@PathVariable Long id,
                                                            @RequestParam BigDecimal preco) {
        log.info("RECEBIDO: Atualizar preço do produto ID {} para {}", id, preco);
        return ResponseEntity.ok(produtosService.atualizaPreco(id, preco));
    }

    //D
    @Operation(summary = "Deletar produto (delete lógico)")
    @DeleteMapping("/deleta/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        log.info("RECEBIDO: DELETE LÓGICO no produto ID {}", id);
        produtosService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
}
