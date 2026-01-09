package warehouse.domain.reception;

import warehouse.domain.products.Fornecedor;
import warehouse.domain.users.OperadorRecepcao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Receção de mercadorias
 * Representa uma receção de produtos de um fornecedor
 * Referenciado no caso de uso: UC07, UC08
 */
public class Recepcao {
    private Long id;
    private LocalDate dataRecepcao;
    private Fornecedor fornecedor;
    private OperadorRecepcao operadorRecepcao;
    private List<LinhaRecepcao> linhasRecepcao;
    private String observacoes;
    private boolean temNaoConformidades;

    /**
     * Construtor completo
     */
    public Recepcao(Long id, LocalDate dataRecepcao, Fornecedor fornecedor,
                    OperadorRecepcao operadorRecepcao) {
        this.id = id;
        this.dataRecepcao = dataRecepcao;
        this.fornecedor = fornecedor;
        this.operadorRecepcao = operadorRecepcao;
        this.linhasRecepcao = new ArrayList<>();
        this.temNaoConformidades = false;
    }

    /**
     * Construtor simplificado - para iniciar nova receção
     * Corresponde à operação registarRecepcao() do UC07
     */
    public Recepcao(Fornecedor fornecedor, OperadorRecepcao operadorRecepcao) {
        this(null, null, fornecedor, operadorRecepcao);
    }

    // Getters
    public Long getId() { return id; }
    public LocalDate getDataRecepcao() { return dataRecepcao; }
    public Fornecedor getFornecedor() { return fornecedor; }
    public OperadorRecepcao getOperadorRecepcao() { return operadorRecepcao; }
    public List<LinhaRecepcao> getLinhasRecepcao() { return linhasRecepcao; }
    public String getObservacoes() { return observacoes; }
    public boolean isTemNaoConformidades() { return temNaoConformidades; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setDataRecepcao(LocalDate dataRecepcao) { this.dataRecepcao = dataRecepcao; }
    public void setFornecedor(Fornecedor fornecedor) { this.fornecedor = fornecedor; }
    public void setOperadorRecepcao(OperadorRecepcao operadorRecepcao) {
        this.operadorRecepcao = operadorRecepcao;
    }
    public void setLinhasRecepcao(List<LinhaRecepcao> linhasRecepcao) {
        this.linhasRecepcao = linhasRecepcao;
    }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public void setTemNaoConformidades(boolean temNaoConformidades) {
        this.temNaoConformidades = temNaoConformidades;
    }

    /**
     * Adiciona uma linha de receção
     * Corresponde aos dados em introduzirDados() do UC07
     */
    public void adicionarLinhaRecepcao(LinhaRecepcao linha) {
        if (linha != null) {
            linhasRecepcao.add(linha);
            linha.setRecepcao(this);

            // Verifica se há não conformidades
            if (linha.temNaoConformidades()) {
                this.temNaoConformidades = true;
            }
        }
    }

    /**
     * Remove uma linha de receção
     */
    public void removerLinhaRecepcao(LinhaRecepcao linha) {
        linhasRecepcao.remove(linha);

        // Reavalia se ainda há não conformidades
        this.temNaoConformidades = linhasRecepcao.stream()
                .anyMatch(LinhaRecepcao::temNaoConformidades);
    }

    /**
     * Finaliza a receção
     * Corresponde à operação confirmarRegistoMercadoria() do UC07
     */
    public void finalizar() {
        if (linhasRecepcao.isEmpty()) {
            throw new IllegalStateException("Receção não pode ser finalizada sem linhas!");
        }
        this.dataRecepcao = LocalDate.now();
    }

    /**
     * Cancela a receção
     * Corresponde à operação cancelar() do UC07 (alt: 9a)
     */
    public void cancelar() {
        // Remove todas as linhas e não conformidades
        linhasRecepcao.clear();
        this.temNaoConformidades = false;
    }

    /**
     * Retorna o número total de linhas
     */
    public int getNumeroLinhas() {
        return linhasRecepcao.size();
    }

    /**
     * Retorna a quantidade total recebida
     */
    public int getQuantidadeTotalRecebida() {
        return linhasRecepcao.stream()
                .mapToInt(LinhaRecepcao::getQuantidade)
                .sum();
    }

    /**
     * Retorna as linhas com não conformidades
     */
    public List<LinhaRecepcao> getLinhasComNaoConformidades() {
        return linhasRecepcao.stream()
                .filter(LinhaRecepcao::temNaoConformidades)
                .toList();
    }

    @Override
    public String toString() {
        return String.format("Receção #%d - %s em %s (%d linhas)%s",
                id != null ? id : 0,
                fornecedor.getNome(),
                dataRecepcao != null ? dataRecepcao.toString() : "Em andamento",
                linhasRecepcao.size(),
                temNaoConformidades ? " [COM NÃO CONFORMIDADES]" : "");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Recepcao recepcao = (Recepcao) obj;
        return id != null && id.equals(recepcao.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}