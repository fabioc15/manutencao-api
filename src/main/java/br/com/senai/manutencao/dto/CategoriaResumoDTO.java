package br.com.senai.manutencao.dto;

import br.com.senai.manutencao.model.Categoria;

public class CategoriaResumoDTO {
    private Long id;
    private String nome;

    public static CategoriaResumoDTO de(Categoria categoria) {
        CategoriaResumoDTO dto = new CategoriaResumoDTO();
        dto.id = categoria.getId();
        dto.nome = categoria.getNome();
        return dto;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
}
