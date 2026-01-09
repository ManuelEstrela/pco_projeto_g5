package warehouse.domain.reception;

import warehouse.domain.products.Product;
import warehouse.domain.stock.Lote;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Linha de Receção
 * Representa uma linha individual de uma receção de mercadorias
 * Referenciado no caso de uso: UC07
 */
public class LinhaRecepcao {
    private Long id;
    private Recepcao recepcao;
    private int linha; // Número sequencial da linha
    private Product produto;
    private int quantidade;
    private Lote lote;
    private LocalDate validade;
    private String estadoStock; // "disponivel", "quarentena"
    private List<NaoConformidade> naoConformidades;

    /**
     * Construtor completo
     */
    public LinhaRecepcao(Long id, Recepcao recepcao, int linha, Product produto,
                         int quantidade, Lote lote, LocalDate validade, String estadoStock) {
        this.id = id;
        this.recepcao = recepcao;
        this.linha = linha;
        this.produto = produto;
        this.quantidade = quantidade;
        this.lote = lote;
        this.validade = validade;
        this.estadoStock = estadoStock;
        this.naoConformidades = new ArrayList<>();
    }

    /**
     * Construtor simplificado - para criar nova linha
     * Corresponde aos dados de introduzirDados() do UC07
     */
    public LinhaRecepcao(int linha, Product produto, int quantidade, String codigoLote, LocalDate validade) {
        this(null, null, linha, produto, quantidade, null, validade, "disponivel");

        // Cria o lote automaticamente
        if (codigoLote != null && !codigoLote.isEmpty()) {
            this.lote = new Lote(codigoLote, produto, validade, quantidade);
        }

        // Valida a validade se o produto exigir
        if (produto.isExigeValidade()) {
            validarValidade();
        }
    }

    // Getters
    public Long getId() { return id; }
    public Recepcao getRecepcao() { return recepcao; }
    public int getLinha() { return linha; }
    public Product getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public Lote getLote() { return lote; }
    public LocalDate getValidade() { return validade; }
    public String getEstadoStock() { return estadoStock; }
    public List<NaoConformidade> getNaoConformidades() { return naoConformidades; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setRecepcao(Recepcao recepcao) { this.recepcao = recepcao; }
    public void setLinha(int linha) { this.linha = linha; }
    public void setProduto(Product produto) { this.produto = produto; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setLote(Lote lote) { this.lote = lote; }
    public void setValidade(LocalDate validade) { this.validade = validade; }
    public void setEstadoStock(String estadoStock) { this.estadoStock = estadoStock; }
    public void setNaoConformidades(List<NaoConformidade> naoConformidades) {
        this.naoConformidades = naoConformidades;
    }

    /**
     * Valida a validade do produto
     * Corresponde à validação em introduzirDados() do UC07 (alt: 6b)
     */
    public void validarValidade() {
        if (produto.isExigeValidade()) {
            if (validade == null) {
                // Validade ausente
                registarNaoConformidade("validade_ausente", "Produto exige validade mas não foi fornecida");
                this.estadoStock = "quarentena";
            } else if (validade.isBefore(LocalDate.now())) {
                // Validade expirada
                registarNaoConformidade("validade_expirada", "Produto com validade expirada");
                this.estadoStock = "quarentena";
            }
        }
    }

    /**
     * Regista uma não conformidade na linha
     * Corresponde à operação registarNaoConformidades() do UC07
     */
    public void registarNaoConformidade(String tipo, String descricao) {
        NaoConformidade nc = new NaoConformidade(tipo, descricao, this);
        naoConformidades.add(nc);
    }

    /**
     * Verifica se a linha tem não conformidades
     */
    public boolean temNaoConformidades() {
        return !naoConformidades.isEmpty();
    }

    /**
     * Coloca a linha em quarentena
     */
    public void colocarEmQuarentena() {
        this.estadoStock = "quarentena";
    }

    /**
     * Verifica se está em quarentena
     */
    public boolean isEmQuarentena() {
        return "quarentena".equals(estadoStock);
    }

    @Override
    public String toString() {
        return String.format("Linha %d: %s x %d - Lote: %s - Validade: %s [%s]%s",
                linha,
                produto.getNome(),
                quantidade,
                lote != null ? lote.getCodigoLote() : "N/A",
                validade != null ? validade.toString() : "N/A",
                estadoStock,
                temNaoConformidades() ? " [NC: " + naoConformidades.size() + "]" : "");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LinhaRecepcao that = (LinhaRecepcao) obj;
        return recepcao != null && recepcao.equals(that.recepcao) && linha == that.linha;
    }

    @Override
    public int hashCode() {
        int result = recepcao != null ? recepcao.hashCode() : 0;
        result = 31 * result + linha;
        return result;
    }
}