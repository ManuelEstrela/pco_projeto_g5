package warehouse.domain.products;

/**
 * Localização física no armazém
 * Representa as diferentes zonas de armazenamento
 * Referenciado nos casos de uso: UC11, UC12, UC22, UC23
 */
public class Localizacao {
    private Long id;
    private String tipo; // e.g., "Armazenamento", "Quarentena", "Doca"
    private String descricao; // e.g., "Estante A1", "Solo B2", "Frigorífico C3"
    private int capacidadeMaxima;
    private boolean suportaFrio;
    private boolean suportaPerigoso;
    private int capacidadeAtual;

    /**
     * Construtor completo
     */
    public Localizacao(Long id, String tipo, String descricao, int capacidadeMaxima,
                       boolean suportaFrio, boolean suportaPerigoso) {
        this.id = id;
        this.tipo = tipo;
        this.descricao = descricao;
        this.capacidadeMaxima = capacidadeMaxima;
        this.suportaFrio = suportaFrio;
        this.suportaPerigoso = suportaPerigoso;
        this.capacidadeAtual = 0;
    }

    /**
     * Construtor simplificado - para criação de novas localizações
     * Corresponde à operação fornecerDados() do UC23
     */
    public Localizacao(String tipo, int capacidadeMaxima, boolean suportaFrio, boolean suportaPerigoso) {
        this(null, tipo, "", capacidadeMaxima, suportaFrio, suportaPerigoso);
    }

    // Getters
    public Long getId() { return id; }
    public String getTipo() { return tipo; }
    public String getDescricao() { return descricao; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public boolean isSuportaFrio() { return suportaFrio; }
    public boolean isSuportaPerigoso() { return suportaPerigoso; }
    public int getCapacidadeAtual() { return capacidadeAtual; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setCapacidadeMaxima(int capacidadeMaxima) { this.capacidadeMaxima = capacidadeMaxima; }
    public void setSuportaFrio(boolean suportaFrio) { this.suportaFrio = suportaFrio; }
    public void setSuportaPerigoso(boolean suportaPerigoso) { this.suportaPerigoso = suportaPerigoso; }
    public void setCapacidadeAtual(int capacidadeAtual) { this.capacidadeAtual = capacidadeAtual; }

    /**
     * Verifica se a localização tem capacidade disponível
     */
    public boolean temCapacidadeDisponivel(int quantidade) {
        return (capacidadeAtual + quantidade) <= capacidadeMaxima;
    }

    /**
     * Adiciona quantidade à localização
     */
    public void adicionarCapacidade(int quantidade) {
        if (temCapacidadeDisponivel(quantidade)) {
            this.capacidadeAtual += quantidade;
        } else {
            throw new IllegalStateException("Capacidade máxima excedida!");
        }
    }

    /**
     * Remove quantidade da localização
     */
    public void removerCapacidade(int quantidade) {
        if (capacidadeAtual >= quantidade) {
            this.capacidadeAtual -= quantidade;
        } else {
            throw new IllegalStateException("Quantidade insuficiente na localização!");
        }
    }

    /**
     * Verifica se a localização é compatível com um produto
     */
    public boolean isCompativelCom(Product produto) {
        if (produto.requereArmazenamentoFrio() && !suportaFrio) {
            return false;
        }
        if (produto.isProdutoPerigoso() && !suportaPerigoso) {
            return false;
        }
        return true;
    }

    /**
     * Atualiza os dados da localização
     * Corresponde à operação editarLocalizacao() do UC23
     */
    public void atualizarDados(String tipo, int capacidadeMaxima, boolean suportaFrio, boolean suportaPerigoso) {
        if (tipo != null && !tipo.isEmpty()) {
            this.tipo = tipo;
        }
        if (capacidadeMaxima > 0) {
            this.capacidadeMaxima = capacidadeMaxima;
        }
        this.suportaFrio = suportaFrio;
        this.suportaPerigoso = suportaPerigoso;
    }

    /**
     * Verifica se a localização pode ser removida
     */
    public boolean podeSerRemovida() {
        return capacidadeAtual == 0;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Capacidade: %d/%d%s%s",
                tipo, descricao, capacidadeAtual, capacidadeMaxima,
                suportaFrio ? " [FRIO]" : "",
                suportaPerigoso ? " [PERIGOSO]" : "");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Localizacao that = (Localizacao) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}