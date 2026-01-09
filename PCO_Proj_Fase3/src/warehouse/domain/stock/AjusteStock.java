package warehouse.domain.stock;

import warehouse.domain.products.Product;
import warehouse.domain.products.Localizacao;
import warehouse.domain.users.Utilizador;
import java.time.LocalDate;

/**
 * Ajuste de Stock
 * Representa um pedido de ajuste manual de stock
 * Referenciado nos casos de uso: UC13, UC16
 */
public class AjusteStock {
    private Long id;
    private Product produto;
    private Localizacao localizacao;
    private int quantidadeAjustada; // Pode ser positivo ou negativo
    private String motivo; // enum (Quebra, Devolucao, Contagem, Extravio)
    private String estado; // "pendente", "aprovado", "rejeitado"
    private LocalDate dataCriacao;
    private LocalDate dataDecisao;
    private Utilizador operador; // Quem criou o ajuste
    private Utilizador gestor; // Quem aprovou/rejeitou
    private String comentario;

    /**
     * Construtor completo
     */
    public AjusteStock(Long id, Product produto, Localizacao localizacao, int quantidadeAjustada,
                       String motivo, String estado, LocalDate dataCriacao, Utilizador operador) {
        this.id = id;
        this.produto = produto;
        this.localizacao = localizacao;
        this.quantidadeAjustada = quantidadeAjustada;
        this.motivo = motivo;
        this.estado = estado;
        this.dataCriacao = dataCriacao;
        this.operador = operador;
    }

    /**
     * Construtor simplificado - para criar novo ajuste
     * Corresponde à operação fornecerDados() do UC16
     */
    public AjusteStock(Product produto, Localizacao localizacao, int quantidadeAjustada,
                       String motivo, Utilizador operador) {
        this(null, produto, localizacao, quantidadeAjustada, motivo, "pendente",
                LocalDate.now(), operador);
    }

    // Getters
    public Long getId() { return id; }
    public Product getProduto() { return produto; }
    public Localizacao getLocalizacao() { return localizacao; }
    public int getQuantidadeAjustada() { return quantidadeAjustada; }
    public String getMotivo() { return motivo; }
    public String getEstado() { return estado; }
    public LocalDate getDataCriacao() { return dataCriacao; }
    public LocalDate getDataDecisao() { return dataDecisao; }
    public Utilizador getOperador() { return operador; }
    public Utilizador getGestor() { return gestor; }
    public String getComentario() { return comentario; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setProduto(Product produto) { this.produto = produto; }
    public void setLocalizacao(Localizacao localizacao) { this.localizacao = localizacao; }
    public void setQuantidadeAjustada(int quantidadeAjustada) { this.quantidadeAjustada = quantidadeAjustada; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }
    public void setDataDecisao(LocalDate dataDecisao) { this.dataDecisao = dataDecisao; }
    public void setOperador(Utilizador operador) { this.operador = operador; }
    public void setGestor(Utilizador gestor) { this.gestor = gestor; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    /**
     * Aprova o ajuste
     * Corresponde à operação confirmar() do UC13 (decisão: aprovar)
     */
    public void aprovar(Utilizador gestor, String comentario) {
        this.estado = "aprovado";
        this.gestor = gestor;
        this.comentario = comentario;
        this.dataDecisao = LocalDate.now();
    }

    /**
     * Rejeita o ajuste
     * Corresponde à operação confirmar() do UC13 (decisão: rejeitar)
     */
    public void rejeitar(Utilizador gestor, String comentario) {
        this.estado = "rejeitado";
        this.gestor = gestor;
        this.comentario = comentario;
        this.dataDecisao = LocalDate.now();
    }

    /**
     * Verifica se o ajuste levaria o stock a negativo
     */
    public boolean levariaStockNegativo(int stockAtual) {
        return (stockAtual + quantidadeAjustada) < 0;
    }

    @Override
    public String toString() {
        return String.format("Ajuste #%d - %s @ %s: %+d (%s) [%s] - Criado por %s em %s",
                id != null ? id : 0,
                produto.getNome(),
                localizacao.getDescricao(),
                quantidadeAjustada,
                motivo,
                estado,
                operador.getNomeUtilizador(),
                dataCriacao);
    }
}