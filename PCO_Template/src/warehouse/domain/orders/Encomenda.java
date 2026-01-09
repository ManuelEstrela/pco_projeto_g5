package warehouse.domain.orders;

import warehouse.domain.users.GestorLogistico;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Encomenda de Loja
 * Representa uma encomenda feita por uma loja ao armazém
 * Referenciado no caso de uso: UC09
 */
public class Encomenda {
    private Long id;
    private String numeroEncomenda;
    private LocalDate dataEncomenda;
    private String estado; // "por_preparar", "preparada", "em_preparacao", "expedida", "entregue"
    private String prioridade; // "Alta", "Normal", "Baixa"
    private Loja loja;
    private GestorLogistico gestorLogistico;
    private List<LinhaEncomenda> linhasEncomenda;
    private LocalDate dataEntregaPrevista;
    private String observacoes;

    /**
     * Construtor completo
     */
    public Encomenda(Long id, String numeroEncomenda, LocalDate dataEncomenda, String estado,
                     String prioridade, Loja loja, GestorLogistico gestorLogistico) {
        this.id = id;
        this.numeroEncomenda = numeroEncomenda;
        this.dataEncomenda = dataEncomenda;
        this.estado = estado;
        this.prioridade = prioridade;
        this.loja = loja;
        this.gestorLogistico = gestorLogistico;
        this.linhasEncomenda = new ArrayList<>();
    }

    /**
     * Construtor simplificado - para criar nova encomenda
     * Corresponde à operação registarEncomenda() do UC09
     */
    public Encomenda(Loja loja, String prioridade, GestorLogistico gestorLogistico) {
        this(null, null, null, "rascunho", prioridade, loja, gestorLogistico);
    }

    // Getters
    public Long getId() { return id; }
    public String getNumeroEncomenda() { return numeroEncomenda; }
    public LocalDate getDataEncomenda() { return dataEncomenda; }
    public String getEstado() { return estado; }
    public String getPrioridade() { return prioridade; }
    public Loja getLoja() { return loja; }
    public GestorLogistico getGestorLogistico() { return gestorLogistico; }
    public List<LinhaEncomenda> getLinhasEncomenda() { return linhasEncomenda; }
    public LocalDate getDataEntregaPrevista() { return dataEntregaPrevista; }
    public String getObservacoes() { return observacoes; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNumeroEncomenda(String numeroEncomenda) { this.numeroEncomenda = numeroEncomenda; }
    public void setDataEncomenda(LocalDate dataEncomenda) { this.dataEncomenda = dataEncomenda; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
    public void setLoja(Loja loja) { this.loja = loja; }
    public void setGestorLogistico(GestorLogistico gestorLogistico) { this.gestorLogistico = gestorLogistico; }
    public void setLinhasEncomenda(List<LinhaEncomenda> linhasEncomenda) { this.linhasEncomenda = linhasEncomenda; }
    public void setDataEntregaPrevista(LocalDate dataEntregaPrevista) {
        this.dataEntregaPrevista = dataEntregaPrevista;
    }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    /**
     * Adiciona uma linha de encomenda
     * Corresponde à operação fornecerDados() do UC09
     */
    public void adicionarLinhaEncomenda(LinhaEncomenda linha) {
        if (linha != null) {
            linhasEncomenda.add(linha);
            linha.setEncomenda(this);
        }
    }

    /**
     * Remove uma linha de encomenda
     */
    public void removerLinhaEncomenda(LinhaEncomenda linha) {
        linhasEncomenda.remove(linha);
    }

    /**
     * Confirma a criação da encomenda
     * Corresponde à operação confirmarCriacao() do UC09
     */
    public void confirmar() {
        if (linhasEncomenda.isEmpty()) {
            throw new IllegalStateException("Encomenda não pode ser confirmada sem linhas!");
        }
        this.dataEncomenda = LocalDate.now();
        this.estado = "por_preparar";

        // Gera número de encomenda se ainda não existe
        if (this.numeroEncomenda == null) {
            this.numeroEncomenda = gerarNumeroEncomenda();
        }
    }

    /**
     * Cancela a encomenda
     * Corresponde à operação cancelar() do UC09 (alt: 6a)
     */
    public void cancelar() {
        linhasEncomenda.clear();
        this.estado = "cancelada";
    }

    /**
     * Marca a encomenda como preparada
     * Usado em confirmarEncomenda() do UC10
     */
    public void marcarComoPreparada() {
        this.estado = "preparada";
    }

    /**
     * Marca a encomenda como em preparação
     */
    public void marcarComoEmPreparacao() {
        this.estado = "em_preparacao";
    }

    /**
     * Retorna o número total de linhas
     */
    public int getNumeroLinhas() {
        return linhasEncomenda.size();
    }

    /**
     * Retorna a quantidade total encomendada
     */
    public int getQuantidadeTotal() {
        return linhasEncomenda.stream()
                .mapToInt(LinhaEncomenda::getQuantidade)
                .sum();
    }

    /**
     * Retorna a quantidade total reservada
     */
    public int getQuantidadeTotalReservada() {
        return linhasEncomenda.stream()
                .mapToInt(LinhaEncomenda::getQuantidadeReservada)
                .sum();
    }

    /**
     * Retorna a quantidade total pendente
     */
    public int getQuantidadeTotalPendente() {
        return linhasEncomenda.stream()
                .mapToInt(LinhaEncomenda::getQuantidadePendente)
                .sum();
    }

    /**
     * Verifica se a encomenda está totalmente reservada
     */
    public boolean isTotalmenteReservada() {
        return getQuantidadeTotalPendente() == 0;
    }

    /**
     * Verifica se a encomenda tem stock parcialmente reservado
     */
    public boolean isParcialmenteReservada() {
        return getQuantidadeTotalReservada() > 0 && getQuantidadeTotalPendente() > 0;
    }

    /**
     * Gera um número de encomenda único
     */
    private String gerarNumeroEncomenda() {
        return String.format("ENC-%s-%04d",
                LocalDate.now().toString().replace("-", ""),
                id != null ? id : 0);
    }

    @Override
    public String toString() {
        return String.format("Encomenda %s - %s [%s] (%d linhas) - Prioridade: %s",
                numeroEncomenda != null ? numeroEncomenda : "Rascunho",
                loja.getNome(),
                estado,
                linhasEncomenda.size(),
                prioridade);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Encomenda that = (Encomenda) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}