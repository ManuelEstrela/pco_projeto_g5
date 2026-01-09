package warehouse.domain.expedition;

import warehouse.domain.products.Product;
import warehouse.domain.stock.Lote;

/**
 * Linha de Expedição
 * Representa uma linha individual de uma expedição
 * Referenciado no caso de uso: UC10
 */
public class LinhaExpedicao {
    private Long id;
    private Expedicao expedicao;
    private Product produto;
    private Lote lote;
    private int quantidade;
    private String observacoes;

    /**
     * Construtor completo
     */
    public LinhaExpedicao(Long id, Expedicao expedicao, Product produto,
                          Lote lote, int quantidade) {
        this.id = id;
        this.expedicao = expedicao;
        this.produto = produto;
        this.lote = lote;
        this.quantidade = quantidade;
    }

    /**
     * Construtor simplificado
     */
    public LinhaExpedicao(Product produto, Lote lote, int quantidade) {
        this(null, null, produto, lote, quantidade);
    }

    // Getters
    public Long getId() { return id; }
    public Expedicao getExpedicao() { return expedicao; }
    public Product getProduto() { return produto; }
    public Lote getLote() { return lote; }
    public int getQuantidade() { return quantidade; }
    public String getObservacoes() { return observacoes; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setExpedicao(Expedicao expedicao) { this.expedicao = expedicao; }
    public void setProduto(Product produto) { this.produto = produto; }
    public void setLote(Lote lote) { this.lote = lote; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    @Override
    public String toString() {
        return String.format("%s x %d - Lote: %s",
                produto.getNome(),
                quantidade,
                lote != null ? lote.getCodigoLote() : "N/A");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LinhaExpedicao that = (LinhaExpedicao) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}