package warehouse.domain.reception;

import java.time.LocalDateTime;

/**
 * Não Conformidade
 * Representa uma não conformidade detectada numa linha de receção
 * Referenciado no caso de uso: UC07 (alt: 6b)
 */
public class NaoConformidade {
    private Long id;
    private String tipo; // "validade_ausente", "validade_expirada", "quantidade_incorreta", "dano", "falta", "excesso"
    private String descricao;
    private LocalDateTime dataRegisto;
    private LinhaRecepcao linhaRecepcao;
    private boolean resolvida;
    private String resolucao;

    /**
     * Construtor completo
     */
    public NaoConformidade(Long id, String tipo, String descricao, LocalDateTime dataRegisto,
                           LinhaRecepcao linhaRecepcao, boolean resolvida, String resolucao) {
        this.id = id;
        this.tipo = tipo;
        this.descricao = descricao;
        this.dataRegisto = dataRegisto;
        this.linhaRecepcao = linhaRecepcao;
        this.resolvida = resolvida;
        this.resolucao = resolucao;
    }

    /**
     * Construtor simplificado - para criar nova não conformidade
     */
    public NaoConformidade(String tipo, String descricao, LinhaRecepcao linhaRecepcao) {
        this(null, tipo, descricao, LocalDateTime.now(), linhaRecepcao, false, null);
    }

    // Getters
    public Long getId() { return id; }
    public String getTipo() { return tipo; }
    public String getDescricao() { return descricao; }
    public LocalDateTime getDataRegisto() { return dataRegisto; }
    public LinhaRecepcao getLinhaRecepcao() { return linhaRecepcao; }
    public boolean isResolvida() { return resolvida; }
    public String getResolucao() { return resolucao; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setDataRegisto(LocalDateTime dataRegisto) { this.dataRegisto = dataRegisto; }
    public void setLinhaRecepcao(LinhaRecepcao linhaRecepcao) { this.linhaRecepcao = linhaRecepcao; }
    public void setResolvida(boolean resolvida) { this.resolvida = resolvida; }
    public void setResolucao(String resolucao) { this.resolucao = resolucao; }

    /**
     * Marca a não conformidade como resolvida
     */
    public void resolver(String resolucao) {
        this.resolvida = true;
        this.resolucao = resolucao;
    }

    /**
     * Retorna o nome legível do tipo
     */
    public String getTipoLegivel() {
        return switch (tipo) {
            case "validade_ausente" -> "Validade Ausente";
            case "validade_expirada" -> "Validade Expirada";
            case "quantidade_incorreta" -> "Quantidade Incorreta";
            case "dano" -> "Produto Danificado";
            case "falta" -> "Falta de Produto";
            case "excesso" -> "Excesso de Produto";
            default -> tipo;
        };
    }

    @Override
    public String toString() {
        return String.format("[NC] %s: %s%s",
                getTipoLegivel(),
                descricao,
                resolvida ? " [RESOLVIDA: " + resolucao + "]" : " [PENDENTE]");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        NaoConformidade that = (NaoConformidade) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}