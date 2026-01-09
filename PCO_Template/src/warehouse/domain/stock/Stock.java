package warehouse.domain.stock;

import warehouse.domain.products.Product;
import warehouse.domain.products.Localizacao;

/**
 * Stock de produtos numa localização específica
 * Representa a quantidade de um produto numa localização
 * Referenciado nos casos de uso: UC07, UC09, UC10, UC11, UC13, UC15
 */
public class Stock {
    private Long id;
    private Product produto;
    private Localizacao localizacao;
    private Lote lote;
    private int quantidade;
    private int quantidadeReservada;
    private String estado; // "disponivel", "quarentena", "bloqueado"

    /**
     * Construtor completo
     */
    public Stock(Long id, Product produto, Localizacao localizacao, Lote lote,
                 int quantidade, int quantidadeReservada, String estado) {
        this.id = id;
        this.produto = produto;
        this.localizacao = localizacao;
        this.lote = lote;
        this.quantidade = quantidade;
        this.quantidadeReservada = quantidadeReservada;
        this.estado = estado;
    }

    /**
     * Construtor simplificado - para criar novo stock
     */
    public Stock(Product produto, Localizacao localizacao, Lote lote, int quantidade, String estado) {
        this(null, produto, localizacao, lote, quantidade, 0, estado);
    }

    // Getters
    public Long getId() { return id; }
    public Product getProduto() { return produto; }
    public Localizacao getLocalizacao() { return localizacao; }
    public Lote getLote() { return lote; }
    public int getQuantidade() { return quantidade; }
    public int getQuantidadeReservada() { return quantidadeReservada; }
    public String getEstado() { return estado; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setProduto(Product produto) { this.produto = produto; }
    public void setLocalizacao(Localizacao localizacao) { this.localizacao = localizacao; }
    public void setLote(Lote lote) { this.lote = lote; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setQuantidadeReservada(int quantidadeReservada) { this.quantidadeReservada = quantidadeReservada; }
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Retorna a quantidade disponível (não reservada)
     */
    public int getQuantidadeDisponivel() {
        return quantidade - quantidadeReservada;
    }

    /**
     * Incrementa quantidade do stock
     * Usado em confirmarRegistoMercadoria() do UC07
     */
    public void incrementarQuantidade(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
        }
    }

    /**
     * Decrementa quantidade do stock
     * Usado em executarTarefas() do UC10
     */
    public void decrementarQuantidade(int quantidade) {
        if (this.quantidade >= quantidade) {
            this.quantidade -= quantidade;
        } else {
            throw new IllegalStateException("Quantidade insuficiente em stock!");
        }
    }

    /**
     * Reserva uma quantidade de stock
     * Usado em confirmarCriacao() do UC09
     */
    public int reservarQuantidade(int quantidadePedida) {
        int disponiveis = getQuantidadeDisponivel();
        int quantidadeAReservar = Math.min(disponiveis, quantidadePedida);

        if (quantidadeAReservar > 0) {
            this.quantidadeReservada += quantidadeAReservar;
        }

        return quantidadeAReservar;
    }

    /**
     * Liberta uma quantidade reservada
     */
    public void libertarReserva(int quantidade) {
        if (this.quantidadeReservada >= quantidade) {
            this.quantidadeReservada -= quantidade;
        }
    }

    /**
     * Ajusta a quantidade do stock
     * Usado em confirmar() do UC13 (aprovar ajuste)
     */
    public void ajustarQuantidade(int quantidadeAjustada) {
        int novaQuantidade = this.quantidade + quantidadeAjustada;
        if (novaQuantidade < 0) {
            throw new IllegalStateException("Ajuste levaria stock a quantidade negativa!");
        }
        this.quantidade = novaQuantidade;
    }

    /**
     * Verifica se o stock está disponível
     */
    public boolean isDisponivel() {
        return "disponivel".equals(estado) && getQuantidadeDisponivel() > 0;
    }

    /**
     * Verifica se o stock está em quarentena
     */
    public boolean isEmQuarentena() {
        return "quarentena".equals(estado);
    }

    @Override
    public String toString() {
        return String.format("%s @ %s - Qtd: %d (Res: %d, Disp: %d) [%s] %s",
                produto.getNome(),
                localizacao.getDescricao(),
                quantidade,
                quantidadeReservada,
                getQuantidadeDisponivel(),
                estado,
                lote != null ? "Lote: " + lote.getCodigoLote() : "");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Stock stock = (Stock) obj;
        return produto.equals(stock.produto) &&
                localizacao.equals(stock.localizacao) &&
                (lote == null ? stock.lote == null : lote.equals(stock.lote));
    }

    @Override
    public int hashCode() {
        int result = produto.hashCode();
        result = 31 * result + localizacao.hashCode();
        result = 31 * result + (lote != null ? lote.hashCode() : 0);
        return result;
    }
}