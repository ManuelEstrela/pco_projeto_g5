package warehouse.domain.expedition;

import java.time.LocalDateTime;

/**
 * Comprovativo de Expedição
 * Documento que comprova a expedição de mercadorias
 * Criado no UC21 ao expedir encomenda
 */
public class Comprovativo {
    private Long id;
    private String numeroComprovativo;
    private LocalDateTime dataEmissao;
    private Expedicao expedicao;
    private Transportador transportador;
    private String assinaturaDigital;
    private String conteudo;

    /**
     * Construtor completo
     */
    public Comprovativo(Long id, String numeroComprovativo, LocalDateTime dataEmissao,
                        Expedicao expedicao, Transportador transportador) {
        this.id = id;
        this.numeroComprovativo = numeroComprovativo;
        this.dataEmissao = dataEmissao;
        this.expedicao = expedicao;
        this.transportador = transportador;
        this.conteudo = gerarConteudo();
    }

    /**
     * Construtor simplificado
     */
    public Comprovativo(Expedicao expedicao, Transportador transportador) {
        this(null, null, LocalDateTime.now(), expedicao, transportador);
        this.numeroComprovativo = gerarNumeroComprovativo();
    }

    // Getters
    public Long getId() { return id; }
    public String getNumeroComprovativo() { return numeroComprovativo; }
    public LocalDateTime getDataEmissao() { return dataEmissao; }
    public Expedicao getExpedicao() { return expedicao; }
    public Transportador getTransportador() { return transportador; }
    public String getAssinaturaDigital() { return assinaturaDigital; }
    public String getConteudo() { return conteudo; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNumeroComprovativo(String numeroComprovativo) { this.numeroComprovativo = numeroComprovativo; }
    public void setDataEmissao(LocalDateTime dataEmissao) { this.dataEmissao = dataEmissao; }
    public void setExpedicao(Expedicao expedicao) { this.expedicao = expedicao; }
    public void setTransportador(Transportador transportador) { this.transportador = transportador; }
    public void setAssinaturaDigital(String assinaturaDigital) { this.assinaturaDigital = assinaturaDigital; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    /**
     * Gera o conteúdo do comprovativo
     */
    private String gerarConteudo() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== COMPROVATIVO DE EXPEDIÇÃO ===\n");
        sb.append(String.format("Número: %s\n", numeroComprovativo));
        sb.append(String.format("Data de Emissão: %s\n", dataEmissao));
        sb.append(String.format("Expedição: %s\n", expedicao.getNumeroExpedicao()));
        sb.append(String.format("Transportador: %s\n", transportador.getNome()));
        sb.append(String.format("Contacto: %s\n\n", transportador.getContacto()));

        sb.append("Encomendas Expedidas:\n");
        for (var enc : expedicao.getEncomendas()) {
            sb.append(String.format("  - %s para %s\n",
                    enc.getNumeroEncomenda(),
                    enc.getLoja().getNome()));
        }

        return sb.toString();
    }

    /**
     * Gera um número de comprovativo único
     */
    private String gerarNumeroComprovativo() {
        return String.format("COMP-%s-%04d",
                LocalDateTime.now().toLocalDate().toString().replace("-", ""),
                expedicao.getId() != null ? expedicao.getId() : 0);
    }

    /**
     * Imprime o comprovativo
     */
    public void imprimir() {
        System.out.println(conteudo);
    }

    @Override
    public String toString() {
        return String.format("Comprovativo %s - %s",
                numeroComprovativo,
                dataEmissao.toLocalDate());
    }
}