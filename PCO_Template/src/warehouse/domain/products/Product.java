package warehouse.domain.products;

import java.time.LocalDate;

/**
 * Produto do armazém
 * Representa os produtos que podem ser armazenados e movimentados
 * Referenciado nos casos de uso: UC05, UC06, UC07, UC09, UC17, UC18
 */
public class Product {
    private Long id;
    private String sku; // Stock Keeping Unit - código único do produto
    private String nome;
    private String unidadeMedida; // e.g., "kg", "litros", "unidade", "125ml"
    private String restricoes; // e.g., "frio", "perigoso"
    private boolean exigeValidade;
    private LocalDate dataCriacao;
    private Fornecedor fornecedor;
    private double pesoUnitario;
    private double volumeUnitario;
    private int quantidadeStock; // Quantidade total em stock

    /**
     * Construtor completo para produto
     */
    public Product(Long id, String sku, String nome, String unidadeMedida,
                   String restricoes, boolean exigeValidade, LocalDate dataCriacao) {
        this.id = id;
        this.sku = sku;
        this.nome = nome;
        this.unidadeMedida = unidadeMedida;
        this.restricoes = restricoes;
        this.exigeValidade = exigeValidade;
        this.dataCriacao = dataCriacao;
        this.quantidadeStock = 0;
    }

    /**
     * Construtor simplificado (sem ID e data) - para criação de novos produtos
     * Corresponde à operação criarProduto() e fornecerDados()
     */
    public Product(String sku, String nome, String unidadeMedida,
                   String restricoes, boolean exigeValidade) {
        this(null, sku, nome, unidadeMedida, restricoes, exigeValidade, LocalDate.now());
    }

    // Getters
    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getNome() { return nome; }
    public String getUnidadeMedida() { return unidadeMedida; }
    public String getRestricoes() { return restricoes; }
    public boolean isExigeValidade() { return exigeValidade; }
    public LocalDate getDataCriacao() { return dataCriacao; }
    public Fornecedor getFornecedor() { return fornecedor; }
    public double getPesoUnitario() { return pesoUnitario; }
    public double getVolumeUnitario() { return volumeUnitario; }
    public int getQuantidadeStock() { return quantidadeStock; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setSku(String sku) { this.sku = sku; }
    public void setNome(String nome) { this.nome = nome; }
    public void setUnidadeMedida(String unidadeMedida) { this.unidadeMedida = unidadeMedida; }
    public void setRestricoes(String restricoes) { this.restricoes = restricoes; }
    public void setExigeValidade(boolean exigeValidade) { this.exigeValidade = exigeValidade; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }
    public void setFornecedor(Fornecedor fornecedor) { this.fornecedor = fornecedor; }
    public void setPesoUnitario(double pesoUnitario) { this.pesoUnitario = pesoUnitario; }
    public void setVolumeUnitario(double volumeUnitario) { this.volumeUnitario = volumeUnitario; }
    public void setQuantidadeStock(int quantidadeStock) { this.quantidadeStock = quantidadeStock; }

    /**
     * Verifica se o produto requer armazenamento refrigerado
     */
    public boolean requereArmazenamentoFrio() {
        return restricoes != null && restricoes.toLowerCase().contains("frio");
    }

    /**
     * Verifica se o produto é perigoso
     */
    public boolean isProdutoPerigoso() {
        return restricoes != null && restricoes.toLowerCase().contains("perigoso");
    }

    /**
     * Atualiza os dados do produto
     * Corresponde à operação alterarDados() do UC17
     */
    public void atualizarDados(String nome, String unidadeMedida, String restricoes, boolean exigeValidade) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
        if (unidadeMedida != null && !unidadeMedida.isEmpty()) {
            this.unidadeMedida = unidadeMedida;
        }
        if (restricoes != null) {
            this.restricoes = restricoes;
        }
        this.exigeValidade = exigeValidade;
    }

    /**
     * Verifica se o produto pode ser removido
     * Um produto só pode ser removido se não tiver stock ou dependências
     */
    public boolean podeSerRemovido() {
        return quantidadeStock == 0;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (Stock: %d %s)%s",
                sku, nome, restricoes != null ? restricoes : "Sem restrições",
                quantidadeStock, unidadeMedida,
                exigeValidade ? " [Exige Validade]" : "");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return sku != null && sku.equals(product.sku);
    }

    @Override
    public int hashCode() {
        return sku != null ? sku.hashCode() : 0;
    }
}