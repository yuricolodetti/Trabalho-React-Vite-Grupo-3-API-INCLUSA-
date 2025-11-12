package br.com.serratec.dto;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    String descricao,
    Double valor,
    String url,
    String categoria
) {}
