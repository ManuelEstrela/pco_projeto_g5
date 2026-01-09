package warehouse.domain.users;

/**
 * Operador de Armazém
 * Responsável por movimentar expedições, produtos e expedir encomendas
 * Casos de uso: UC12, UC15, UC21
 */
public class OperadorArmazem extends Utilizador {

    private boolean certificadoEmpilhador;

    public OperadorArmazem(Long id, String primeiroNome, String ultimoNome, String email,
                           String nomeUtilizador, String password, boolean certificadoEmpilhador) {
        super(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, "OperadorArmazem");
        this.certificadoEmpilhador = certificadoEmpilhador;
    }

    public OperadorArmazem(String primeiroNome, String ultimoNome, String email,
                           String nomeUtilizador, String password) {
        this(null, primeiroNome, ultimoNome, email, nomeUtilizador, password, false);
    }

    public boolean isCertificadoEmpilhador() { return certificadoEmpilhador; }
    public void setCertificadoEmpilhador(boolean certificadoEmpilhador) {
        this.certificadoEmpilhador = certificadoEmpilhador;
    }
}