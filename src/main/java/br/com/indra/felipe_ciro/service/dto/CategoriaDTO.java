package br.com.indra.felipe_ciro.service.dto;

import lombok.Data;

@Data
public class CategoriaDTO {

    private Long id;
    private String nome;
    private Long categoriaPaiId;

}