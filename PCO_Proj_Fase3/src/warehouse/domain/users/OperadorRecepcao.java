package warehouse.domain.users;

/**
 * Operador de Receção
 * Responsável por registar receções de mercadorias
 * Casos de uso: UC07
 */
public class OperadorRecepcao extends Utilizador {

    private boolean certificadoConformidade;

    public OperadorRecepcao(Long id, String primeiroNome, String ultimoNome, String email,
                            String nomeUtilizador, String password, boolean certificadoConformidade) {
        super(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, "OperadorRecepcao");
        this.certificadoConformidade = certificadoConformidade;
    }

    public OperadorRecepcao(String primeiroNome, String ultimoNome, String email,
                            String nomeUtilizador, String password) {
        this(null, primeiroNome, ultimoNome, email, nomeUtilizador, password, true);
    }

    public boolean isCertificadoConformidade() { return certificadoConformidade; }
    public void setCertificadoConformidade(boolean certificadoConformidade) {
        this.certificadoConformidade = certificadoConformidade;
    }
}