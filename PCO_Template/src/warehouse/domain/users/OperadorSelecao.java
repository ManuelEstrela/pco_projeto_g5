package warehouse.domain.users;

/**
 * Operador de Seleção
 * Responsável por preparar expedições
 * Casos de uso: UC10
 */
public class OperadorSelecao extends Utilizador {

    private double produtividadeMedia;

    public OperadorSelecao(Long id, String primeiroNome, String ultimoNome, String email,
                           String nomeUtilizador, String password, double produtividadeMedia) {
        super(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, "OperadorSelecao");
        this.produtividadeMedia = produtividadeMedia;
    }

    public OperadorSelecao(String primeiroNome, String ultimoNome, String email,
                           String nomeUtilizador, String password) {
        this(null, primeiroNome, ultimoNome, email, nomeUtilizador, password, 0.0);
    }

    public double getProdutividadeMedia() { return produtividadeMedia; }
    public void setProdutividadeMedia(double produtividadeMedia) {
        this.produtividadeMedia = produtividadeMedia;
    }
}