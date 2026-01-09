package warehouse.domain.expedition;

import java.time.LocalDateTime;

/**
 * Manifesto de Carga
 * Documento que lista os itens de uma expedição
 * Criado no UC10 ao confirmar preparação
 */
public class Manifesto {
    private Long id;
    private String numeroManifesto;
    private LocalDateTime dataGeracao;
    private Expedicao expedicao;
    private String conteudo;

    /**
     * Construtor completo
     */
    public Manifesto(Long id, String numeroManifesto, LocalDateTime dataGeracao, Expedicao expedicao) {
        this.id = id;
        this.numeroManifesto = numeroManifesto;
        this.dataGeracao = dataGeracao;
        this.expedicao = expedicao;
        this.conteudo = gerarConteudo();
    }

    /**
     * Construtor simplificado - para criar novo manifesto
     */
    public Manifesto(Expedicao expedicao) {
        this(null, null, LocalDateTime.now(), expedicao);
        this.numeroManifesto = gerarNumeroManifesto();
    }

    // Getters
    public Long getId() { return id; }
    public String getNumeroManifesto() { return numeroManifesto; }
    public LocalDateTime getDataGeracao() { return dataGeracao; }
    public Expedicao getExpedicao() { return expedicao; }
    public String getConteudo() { return conteudo; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNumeroManifesto(String numeroManifesto) { this.numeroManifesto = numeroManifesto; }
    public void setDataGeracao(LocalDateTime dataGeracao) { this.dataGeracao = dataGeracao; }
    public void setExpedicao(Expedicao expedicao) { this.expedicao = expedicao; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    /**
     * Gera o conteúdo do manifesto
     */
    private String gerarConteudo() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== MANIFESTO DE CARGA ===\n");
        sb.append(String.format("Número: %s\n", numeroManifesto));
        sb.append(String.format("Data: %s\n", dataGeracao));
        sb.append(String.format("Expedição: %s\n\n", expedicao.getNumeroExpedicao()));

        sb.append("Encomendas:\n");
        for (var enc : expedicao.getEncomendas()) {
            sb.append(String.format("  - %s (%s)\n", enc.getNumeroEncomenda(), enc.getLoja().getNome()));
        }

        sb.append("\nItens:\n");
        for (var linha : expedicao.getLinhasExpedicao()) {
            sb.append(String.format("  - %s x %d\n", linha.getProduto().getNome(), linha.getQuantidade()));
        }

        return sb.toString();
    }

    /**
     * Gera um número de manifesto único
     */
    private String gerarNumeroManifesto() {
        return String.format("MAN-%s-%04d",
                LocalDateTime.now().toLocalDate().toString().replace("-", ""),
                expedicao.getId() != null ? expedicao.getId() : 0);
    }

    /**
     * Imprime o manifesto
     */
    public void imprimir() {
        System.out.println(conteudo);
    }

    @Override
    public String toString() {
        return String.format("Manifesto %s - %s", numeroManifesto, dataGeracao.toLocalDate());
    }
}