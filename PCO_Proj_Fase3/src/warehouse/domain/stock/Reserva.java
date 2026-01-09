package warehouse.domain.stock;

import warehouse.domain.orders.LinhaEncomenda;

/**
 * Reserva de stock para uma encomenda
 * Representa a alocação de stock para uma linha de encomenda
 * Referenciado no caso de uso: UC09, UC10
 */
public class Reserva {
    private Long id;
    private int quantidadeReservada;
    private Stock stock;
    private LinhaEncomenda linhaEncomenda;
    private String estado; // "ativa", "finalizada", "cancelada"

    /**
     * Construtor completo
     */
    public Reserva(Long id, int quantidadeReservada, Stock stock,
                   LinhaEncomenda linhaEncomenda, String estado) {
        this.id = id;
        this.quantidadeReservada = quantidadeReservada;
        this.stock = stock;
        this.linhaEncomenda = linhaEncomenda;
        this.estado = estado;
    }

    /**
     * Construtor simplificado - para criar nova reserva
     */
    public Reserva(int quantidadeReservada, Stock stock, LinhaEncomenda linhaEncomenda) {
        this(null, quantidadeReservada, stock, linhaEncomenda, "ativa");
    }

    // Getters
    public Long getId() { return id; }
    public int getQuantidadeReservada() { return quantidadeReservada; }
    public Stock getStock() { return stock; }
    public LinhaEncomenda getLinhaEncomenda() { return linhaEncomenda; }
    public String getEstado() { return estado; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setQuantidadeReservada(int quantidadeReservada) { this.quantidadeReservada = quantidadeReservada; }
    public void setStock(Stock stock) { this.stock = stock; }
    public void setLinhaEncomenda(LinhaEncomenda linhaEncomenda) { this.linhaEncomenda = linhaEncomenda; }
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Finaliza a reserva
     * Usado em executarTarefas() do UC10
     */
    public void finalizar() {
        this.estado = "finalizada";
    }

    /**
     * Cancela a reserva
     */
    public void cancelar() {
        this.estado = "cancelada";
        // Liberta a quantidade reservada no stock
        if (stock != null) {
            stock.libertarReserva(quantidadeReservada);
        }
    }

    @Override
    public String toString() {
        return String.format("Reserva %d un. - %s [%s]",
                quantidadeReservada,
                stock != null ? stock.getProduto().getNome() : "N/A",
                estado);
    }
}