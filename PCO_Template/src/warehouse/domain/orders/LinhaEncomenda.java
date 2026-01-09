package warehouse.domain.orders;

import warehouse.domain.products.Product;
import warehouse.domain.stock.Reserva;
import java.util.ArrayList;
import java.util.List;

/**
 * Linha de Encomenda
 * Representa uma linha individual de uma encomenda
 * Referenciado no caso de uso: UC09
 */
public class LinhaEncomenda {
    private Long id;
    private Encomenda encomenda;
    private Product produto;
    private int quantidade;
    private int quantidadeReservada;
    private int quantidadePendente;
    private List<Reserva> reservas;

    /**
     * Construtor completo
     */
    public LinhaEncomenda(Long id, Encomenda encomenda, Product produto, int quantidade,
                          int quantidadeReservada, int quantidadePendente) {
        this.id = id;
        this.encomenda = encomenda;
        this.produto = produto;
        this.quantidade = quantidade;
        this.quantidadeReservada = quantidadeReservada;
        this.quantidadePendente = quantidadePendente;
        this.reservas = new ArrayList<>();
    }

    /**
     * Construtor simplificado - para criar nova linha
     * Corresponde aos dados em fornecerDados() do UC09
     */
    public LinhaEncomenda(Product produto, int quantidade) {
        this(null, null, produto, quantidade, 0, quantidade);
    }

    // Getters
    public Long getId() { return id; }
    public Encomenda getEncomenda() { return encomenda; }
    public Product getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public int getQuantidadeReservada() { return quantidadeReservada; }
    public int getQuantidadePendente() { return quantidadePendente; }
    public List<Reserva> getReservas() { return reservas; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setEncomenda(Encomenda encomenda) { this.encomenda = encomenda; }
    public void setProduto(Product produto) { this.produto = produto; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setQuantidadeReservada(int quantidadeReservada) {
        this.quantidadeReservada = quantidadeReservada;
    }
    public void setQuantidadePendente(int quantidadePendente) {
        this.quantidadePendente = quantidadePendente;
    }
    public void setReservas(List<Reserva> reservas) { this.reservas = reservas; }

    /**
     * Adiciona uma reserva à linha
     */
    public void adicionarReserva(Reserva reserva) {
        if (reserva != null) {
            reservas.add(reserva);
            reserva.setLinhaEncomenda(this);
        }
    }

    /**
     * Reserva uma quantidade de stock
     * Corresponde à lógica em confirmarCriacao() do UC09
     */
    public void reservarQuantidade(int quantidadeAReservar) {
        if (quantidadeAReservar > 0) {
            this.quantidadeReservada += quantidadeAReservar;
            this.quantidadePendente = quantidade - quantidadeReservada;
        }
    }

    /**
     * Define a quantidade reservada e pendente
     * Usado quando há stock insuficiente (UC09 alt: 5a)
     */
    public void definirReservaParcia(int quantidadeReservada) {
        this.quantidadeReservada = Math.min(quantidadeReservada, quantidade);
        this.quantidadePendente = quantidade - this.quantidadeReservada;
    }

    /**
     * Verifica se a linha está totalmente reservada
     */
    public boolean isTotalmenteReservada() {
        return quantidadePendente == 0;
    }

    /**
     * Verifica se a linha está parcialmente reservada
     */
    public boolean isParcialmenteReservada() {
        return quantidadeReservada > 0 && quantidadePendente > 0;
    }

    /**
     * Verifica se a linha não tem reservas
     */
    public boolean isSemReserva() {
        return quantidadeReservada == 0;
    }

    /**
     * Retorna o percentual reservado
     */
    public double getPercentualReservado() {
        if (quantidade == 0) return 0.0;
        return (double) quantidadeReservada / quantidade * 100.0;
    }

    @Override
    public String toString() {
        return String.format("%s x %d (Res: %d, Pend: %d) [%.1f%%]",
                produto.getNome(),
                quantidade,
                quantidadeReservada,
                quantidadePendente,
                getPercentualReservado());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LinhaEncomenda that = (LinhaEncomenda) obj;
        return encomenda != null && encomenda.equals(that.encomenda) &&
                produto != null && produto.equals(that.produto);
    }

    @Override
    public int hashCode() {
        int result = encomenda != null ? encomenda.hashCode() : 0;
        result = 31 * result + (produto != null ? produto.hashCode() : 0);
        return result;
    }
}