package warehouse.domain.expedition;

import warehouse.domain.products.Localizacao;
import warehouse.domain.users.Utilizador;
import java.time.LocalDateTime;

/**
 * Histórico de Movimentação de Expedição
 * Regista as movimentações de uma expedição entre localizações
 * Referenciado no caso de uso: UC12
 */
public class HistoricoMovimentacao {
    private Long id;
    private LocalDateTime dataMovimentacao;
    private Localizacao localizacaoOrigem;
    private Localizacao localizacaoDestino;
    private Utilizador operador;
    private Expedicao expedicao;
    private String observacoes;

    /**
     * Construtor completo
     */
    public HistoricoMovimentacao(Long id, LocalDateTime dataMovimentacao,
                                 Localizacao localizacaoOrigem, Localizacao localizacaoDestino,
                                 Utilizador operador, Expedicao expedicao) {
        this.id = id;
        this.dataMovimentacao = dataMovimentacao;
        this.localizacaoOrigem = localizacaoOrigem;
        this.localizacaoDestino = localizacaoDestino;
        this.operador = operador;
        this.expedicao = expedicao;
    }

    /**
     * Construtor simplificado - para criar novo histórico
     * Corresponde ao registo criado em confirmar() do UC12
     */
    public HistoricoMovimentacao(Localizacao localizacaoOrigem, Localizacao localizacaoDestino,
                                 Utilizador operador, Expedicao expedicao) {
        this(null, LocalDateTime.now(), localizacaoOrigem, localizacaoDestino, operador, expedicao);
    }

    // Getters
    public Long getId() { return id; }
    public LocalDateTime getDataMovimentacao() { return dataMovimentacao; }
    public Localizacao getLocalizacaoOrigem() { return localizacaoOrigem; }
    public Localizacao getLocalizacaoDestino() { return localizacaoDestino; }
    public Utilizador getOperador() { return operador; }
    public Expedicao getExpedicao() { return expedicao; }
    public String getObservacoes() { return observacoes; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setDataMovimentacao(LocalDateTime dataMovimentacao) { this.dataMovimentacao = dataMovimentacao; }
    public void setLocalizacaoOrigem(Localizacao localizacaoOrigem) { this.localizacaoOrigem = localizacaoOrigem; }
    public void setLocalizacaoDestino(Localizacao localizacaoDestino) { this.localizacaoDestino = localizacaoDestino; }
    public void setOperador(Utilizador operador) { this.operador = operador; }
    public void setExpedicao(Expedicao expedicao) { this.expedicao = expedicao; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    @Override
    public String toString() {
        return String.format("[%s] %s → %s (por %s)",
                dataMovimentacao.toLocalDate(),
                localizacaoOrigem != null ? localizacaoOrigem.getDescricao() : "N/A",
                localizacaoDestino.getDescricao(),
                operador.getNomeUtilizador());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        HistoricoMovimentacao that = (HistoricoMovimentacao) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}