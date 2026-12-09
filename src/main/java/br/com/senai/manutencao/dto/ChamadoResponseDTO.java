package br.com.senai.manutencao.dto;

import br.com.senai.manutencao.model.Chamado;
import br.com.senai.manutencao.model.Prioridade;
import br.com.senai.manutencao.model.StatusChamado;
import java.time.LocalDateTime;

public class ChamadoResponseDTO {
    private Long id;
    private String titulo;
    private String descricao;
    private String local;
    private Prioridade prioridade;
    private StatusChamado status;
    private LocalDateTime dataAbertura;
    private CategoriaResumoDTO categoria;

    public static ChamadoResponseDTO de(Chamado chamado) {
        ChamadoResponseDTO dto = new ChamadoResponseDTO();
        dto.id = chamado.getId();
        dto.titulo = chamado.getTitulo();
        dto.descricao = chamado.getDescricao();
        dto.local = chamado.getLocal();
        dto.prioridade = chamado.getPrioridade();
        dto.status = chamado.getStatus();
        dto.dataAbertura = chamado.getDataAbertura();
        dto.categoria = CategoriaResumoDTO.de(chamado.getCategoria());
        return dto;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getLocal() { return local; }
    public Prioridade getPrioridade() { return prioridade; }
    public StatusChamado getStatus() { return status; }
    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public CategoriaResumoDTO getCategoria() { return categoria; }
}
