package br.com.fatec.catalogo.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_AUDITORIA")
public class AuditoriaModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String acao;

    @Column(nullable = false)
    private String entidade;

    @Column(name = "nome_entidade", nullable = false)
    private String nomeEntidade;

    @Column(length = 500)
    private String detalhes;

    @Column(name = "usuario_responsavel", nullable = false)
    private String usuarioResponsavel;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @PrePersist
    protected void onCreate() {
        this.dataHora = LocalDateTime.now();
    }

    public AuditoriaModel() {}

    public AuditoriaModel(String acao, String entidade, String nomeEntidade, String detalhes, String usuarioResponsavel) {
        this.acao = acao;
        this.entidade = entidade;
        this.nomeEntidade = nomeEntidade;
        this.detalhes = detalhes;
        this.usuarioResponsavel = usuarioResponsavel;
    }

    public Long getId() { return id; }
    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }
    public String getEntidade() { return entidade; }
    public void setEntidade(String entidade) { this.entidade = entidade; }
    public String getNomeEntidade() { return nomeEntidade; }
    public void setNomeEntidade(String nomeEntidade) { this.nomeEntidade = nomeEntidade; }
    public String getDetalhes() { return detalhes; }
    public void setDetalhes(String detalhes) { this.detalhes = detalhes; }
    public String getUsuarioResponsavel() { return usuarioResponsavel; }
    public void setUsuarioResponsavel(String usuarioResponsavel) { this.usuarioResponsavel = usuarioResponsavel; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
