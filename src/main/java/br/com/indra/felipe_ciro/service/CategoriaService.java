package br.com.indra.felipe_ciro.service;

import br.com.indra.felipe_ciro.model.Categoria;
import br.com.indra.felipe_ciro.repository.CategoriaRepository;
import br.com.indra.felipe_ciro.service.dto.CategoriaDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<CategoriaDTO> getAll() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public CategoriaDTO getById(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
        return toDTO(categoria);
    }

    public CategoriaDTO criar(Categoria categoria) {
        Categoria salva = categoriaRepository.save(categoria);
        return toDTO(salva);
    }

    public CategoriaDTO atualizar(Long id, Categoria categoriaNova) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        categoriaExistente.setNome(categoriaNova.getNome());
        categoriaExistente.setCategoriaPai(categoriaNova.getCategoriaPai());

        Categoria salva = categoriaRepository.save(categoriaExistente);
        return toDTO(salva);
    }

    public void deletar(Long id) {
        categoriaRepository.deleteById(id);
    }

// mapping do DTO
    private CategoriaDTO toDTO(Categoria c) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(c.getId());
        dto.setNome(c.getNome());
        // Returns only the parent's ID, not the full object — prevents infinite recursion
        if (c.getCategoriaPai() != null) {
            dto.setCategoriaPaiId(c.getCategoriaPai().getId());
        }
        return dto;
    }

}
