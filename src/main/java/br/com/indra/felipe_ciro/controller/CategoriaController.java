package br.com.indra.felipe_ciro.controller;

import br.com.indra.felipe_ciro.model.Categoria;
import br.com.indra.felipe_ciro.service.CategoriaService;
import br.com.indra.felipe_ciro.service.dto.CategoriaDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "Categorias", description = "Endpoints para gerenciamento de categorias")
@RequestMapping("/categories")
public class CategoriaController {

    private final CategoriaService categoriaService;

    //C
    @Operation(summary = "Criar categoria")
    @PostMapping("/cria")
    public ResponseEntity<CategoriaDTO> criar(@RequestBody Categoria categoria) {
        log.info("RECEBIDO: Criar categoria com nome '{}'", categoria.getNome());
        CategoriaDTO novaCategoria = categoriaService.criar(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaCategoria);
    }

    //R
    @Operation(summary = "Listar todas as categorias", description = "Retorna uma lista contendo todas as categorias")
    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> getAll() {
        log.info("RECEBIDO: Listar todas as categorias");
        return ResponseEntity.ok(categoriaService.getAll());
    }

    @Operation(summary = "Buscar categoria por ID", description = "Busca e retorna informações de uma categoria de acordo com o ID fornecido.")
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> getById(@PathVariable Long id) {
        log.info("RECEBIDO: Buscar categoria pelo ID {}", id);
        return ResponseEntity.ok(categoriaService.getById(id));
    }

    //U
    @Operation(summary = "Atualizar categoria", description = "Atualiza o nome de uma categoria já existente.")
    @PutMapping("/atualiza")
    public ResponseEntity<CategoriaDTO> atualizar(@RequestParam Long id,
                                                  @RequestBody Categoria categoria) {
        log.info("RECEBIDO: Atualização da categoria ID {}", id);
        return ResponseEntity.ok(categoriaService.atualizar(id, categoria));
    }

    //D
    @Operation(summary = "Deletar categoria", description = "Remove uma categoria do banco de dados definitivamente (Delete Físico).")
    @DeleteMapping("/deleta/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        log.info("RECEBIDO: DELETE FISICO da categoria ID {}", id);
        categoriaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
