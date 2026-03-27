package br.com.indra.felipe_ciro.service.dto;

import br.com.indra.felipe_ciro.model.TipoTransacao;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransacaoEstoqueDTO {

    private Long id;
    private Long produtoId;
    private String nomeProduto;
    private Integer quantidade; //DELTA (variação entradas e saidas) -> quantidade
    private TipoTransacao tipo;
    private LocalDateTime dataTransacao;

}