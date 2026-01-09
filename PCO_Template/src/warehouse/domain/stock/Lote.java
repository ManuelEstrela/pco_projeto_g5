package warehouse.domain.stock;

import warehouse.domain.products.Product;
import java.time.LocalDate;

/**
 * Lote de produtos
 * Representa um lote específico de um produto com data de validade
 * Referenciado nos casos de uso: UC07, UC09, UC10
 */
public class Lote {
    private Long id;
    private String codigoLote;
    private Product produto;
    private LocalDate dataFabrico;
    private LocalDate dataValidade;
    private int quantidadeInicial;
    private int quantidadeAtual;
    private String estado; // "disponivel", "reservado", "quarentena", "expirado"

    /**
     * Construtor completo
     */
    public Lote(Long id, String codigoLote, Product produto, LocalDate dataFabrico,
                LocalDate dataValidade, int quantidadeInicial, String estado) {
        this.id = id;
        this.codigoLote = codigoLote;
        this.produto = produto;
        this.dataFabrico = dataFabrico;
        this.dataValidade = dataValidade;
        this.quantidadeInicial = quantidadeInicial;
        this.quantidadeAtual = quantidadeInicial;
        this.estado = estado;
    }

    /**
     * Construtor simplificado - para receção de mercadorias
     * Corresponde aos dados fornecidos em introduzirDados() do UC07
     */
    public Lote(String codigoLote, Product produto, LocalDate dataValidade, int quantidade) {
        this(null, codigoLote, produto, LocalDate.now(), dataValidade, quantidade, "disponivel");
    }

    // Getters
    public Long getId() { return id; }
    public String getCodigoLote() { return codigoLote; }
    public Product getProduto() { return produto; }
    public LocalDate getDataFabrico() { return dataFabrico; }
    public LocalDate getDataValidade() { return dataValidade; }
    public int getQuantidadeInicial() { return quantidadeInicial; }
    public int getQuantidadeAtual() { return quantidadeAtual; }
    public String getEstado() { return estado; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setCodigoLote(String codigoLote) { this.codigoLote = codigoLote; }
    public void setProduto(Product produto) { this.produto = produto; }
    public void setDataFabrico(LocalDate dataFabrico) { this.dataFabrico = dataFabrico; }
    public void setDataValidade(LocalDate dataValidade) { this.dataValidade = dataValidade; }
    public void setQuantidadeInicial(int quantidadeInicial) { this.quantidadeInicial = quantidadeInicial; }
    public void setQuantidadeAtual(int quantidadeAtual) { this.quantidadeAtual = quantidadeAtual; }
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Verifica se o lote está expirado
     * Usado na validação de receções (UC07)
     */
    public boolean isExpirado() {
        if (dataValidade == null) return false;
        return LocalDate.now().isAfter(dataValidade);
    }

    /**
     * Verifica se o lote está próximo da expiração (30 dias)
     */
    public boolean isProximoExpiracao() {
        if (dataValidade == null) return false;
        return LocalDate.now().plusDays(30).isAfter(dataValidade);
    }

    /**
     * Valida a validade do lote
     * Retorna true se a validade é válida, false caso contrário
     */
    public boolean validarValidade() {
        if (produto.isExigeValidade()) {
            return dataValidade != null && !isExpirado();
        }
        return true; // Produto não exige validade
    }

    /**
     * Coloca o lote em quarentena
     * Corresponde ao estado "quarentena" no UC07 (alt: 6b)
     */
    public void colocarEmQuarentena() {
        this.estado = "quarentena";
    }

    /**
     * Remove quantidade do lote
     */
    public void removerQuantidade(int quantidade) {
        if (quantidadeAtual >= quantidade) {
            this.quantidadeAtual -= quantidade;
        } else {
            throw new IllegalStateException("Quantidade insuficiente no lote!");
        }
    }

    /**
     * Adiciona quantidade ao lote
     */
    public void adicionarQuantidade(int quantidade) {
        this.quantidadeAtual += quantidade;
    }

    @Override
    public String toString() {
        return String.format("Lote %s - %s (Qtd: %d) - Validade: %s [%s]",
                codigoLote, produto.getNome(), quantidadeAtual,
                dataValidade != null ? dataValidade.toString() : "N/A",
                estado);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Lote lote = (Lote) obj;
        return codigoLote != null && codigoLote.equals(lote.codigoLote);
    }

    @Override
    public int hashCode() {
        return codigoLote != null ? codigoLote.hashCode() : 0;
    }
}