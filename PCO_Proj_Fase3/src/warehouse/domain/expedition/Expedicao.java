package warehouse.domain.expedition;

import warehouse.domain.orders.Encomenda;
import warehouse.domain.products.Localizacao;
import warehouse.domain.users.OperadorSelecao;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Expedição
 * Representa uma expedição que consolida uma ou mais encomendas
 * Referenciado nos casos de uso: UC10, UC12, UC21
 */
public class Expedicao {
    private Long id;
    private String numeroExpedicao;
    private LocalDateTime dataCriacao;
    private LocalDate dataPreparacao;
    private LocalDate dataExpedicao;
    private String estado; // "por_preparar", "por_expedir", "expedida", "em_transito", "entregue"
    private Localizacao localizacao;
    private OperadorSelecao operadorSelecao;
    private Transportador transportador;
    private List<Encomenda> encomendas;
    private List<LinhaExpedicao> linhasExpedicao;
    private Manifesto manifesto;
    private Comprovativo comprovativo;

    /**
     * Construtor completo
     */
    public Expedicao(Long id, String numeroExpedicao, LocalDateTime dataCriacao,
                     String estado, OperadorSelecao operadorSelecao) {
        this.id = id;
        this.numeroExpedicao = numeroExpedicao;
        this.dataCriacao = dataCriacao;
        this.estado = estado;
        this.operadorSelecao = operadorSelecao;
        this.encomendas = new ArrayList<>();
        this.linhasExpedicao = new ArrayList<>();
    }

    /**
     * Construtor simplificado - para criar nova expedição
     * Corresponde à operação selecionarEncomendas() do UC10
     */
    public Expedicao(List<Encomenda> encomendas, OperadorSelecao operadorSelecao) {
        this(null, null, LocalDateTime.now(), "por_preparar", operadorSelecao);
        this.encomendas = new ArrayList<>(encomendas);
    }

    // Getters
    public Long getId() { return id; }
    public String getNumeroExpedicao() { return numeroExpedicao; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDate getDataPreparacao() { return dataPreparacao; }
    public LocalDate getDataExpedicao() { return dataExpedicao; }
    public String getEstado() { return estado; }
    public Localizacao getLocalizacao() { return localizacao; }
    public OperadorSelecao getOperadorSelecao() { return operadorSelecao; }
    public Transportador getTransportador() { return transportador; }
    public List<Encomenda> getEncomendas() { return encomendas; }
    public List<LinhaExpedicao> getLinhasExpedicao() { return linhasExpedicao; }
    public Manifesto getManifesto() { return manifesto; }
    public Comprovativo getComprovativo() { return comprovativo; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNumeroExpedicao(String numeroExpedicao) { this.numeroExpedicao = numeroExpedicao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    public void setDataPreparacao(LocalDate dataPreparacao) { this.dataPreparacao = dataPreparacao; }
    public void setDataExpedicao(LocalDate dataExpedicao) { this.dataExpedicao = dataExpedicao; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setLocalizacao(Localizacao localizacao) { this.localizacao = localizacao; }
    public void setOperadorSelecao(OperadorSelecao operadorSelecao) { this.operadorSelecao = operadorSelecao; }
    public void setTransportador(Transportador transportador) { this.transportador = transportador; }
    public void setEncomendas(List<Encomenda> encomendas) { this.encomendas = encomendas; }
    public void setLinhasExpedicao(List<LinhaExpedicao> linhasExpedicao) { this.linhasExpedicao = linhasExpedicao; }
    public void setManifesto(Manifesto manifesto) { this.manifesto = manifesto; }
    public void setComprovativo(Comprovativo comprovativo) { this.comprovativo = comprovativo; }

    /**
     * Adiciona uma encomenda à expedição
     */
    public void adicionarEncomenda(Encomenda encomenda) {
        if (encomenda != null && !encomendas.contains(encomenda)) {
            encomendas.add(encomenda);
        }
    }

    /**
     * Adiciona uma linha de expedição
     */
    public void adicionarLinhaExpedicao(LinhaExpedicao linha) {
        if (linha != null) {
            linhasExpedicao.add(linha);
            linha.setExpedicao(this);
        }
    }

    /**
     * Confirma a preparação da expedição
     * Corresponde à operação confirmarEncomenda() do UC10
     */
    public void confirmarPreparacao() {
        this.estado = "por_expedir";
        this.dataPreparacao = LocalDate.now();

        // Gera número de expedição se ainda não existe
        if (this.numeroExpedicao == null) {
            this.numeroExpedicao = gerarNumeroExpedicao();
        }

        // Marca as encomendas como preparadas
        for (Encomenda encomenda : encomendas) {
            encomenda.marcarComoPreparada();
        }

        // Cria o manifesto
        this.manifesto = new Manifesto(this);
    }

    /**
     * Move a expedição para uma nova localização
     * Corresponde à operação confirmar() do UC12
     */
    public void moverPara(Localizacao novaLocalizacao) {
        if (!"por_expedir".equals(estado)) {
            throw new IllegalStateException("Apenas expedições 'por_expedir' podem ser movidas!");
        }

        Localizacao localizacaoAnterior = this.localizacao;
        this.localizacao = novaLocalizacao;

        // Regista no histórico (será feito no controller)
    }

    /**
     * Expede a encomenda
     * Corresponde à operação confirmar() do UC21
     */
    public void expedir(Transportador transportador) {
        if (!"por_expedir".equals(estado)) {
            throw new IllegalStateException("Expedição não está pronta para ser expedida!");
        }

        this.estado = "expedida";
        this.dataExpedicao = LocalDate.now();
        this.transportador = transportador;

        // Cria o comprovativo
        this.comprovativo = new Comprovativo(this, transportador);
    }

    /**
     * Verifica se a expedição pode ser movida
     */
    public boolean podeSerMovida() {
        return "por_expedir".equals(estado);
    }

    /**
     * Gera um número de expedição único
     */
    private String gerarNumeroExpedicao() {
        return String.format("EXP-%s-%04d",
                LocalDate.now().toString().replace("-", ""),
                id != null ? id : 0);
    }

    /**
     * Retorna o número total de encomendas
     */
    public int getNumeroEncomendas() {
        return encomendas.size();
    }

    @Override
    public String toString() {
        return String.format("Expedição %s [%s] - %d encomendas - Localização: %s",
                numeroExpedicao != null ? numeroExpedicao : "Nova",
                estado,
                encomendas.size(),
                localizacao != null ? localizacao.getDescricao() : "N/A");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Expedicao that = (Expedicao) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}