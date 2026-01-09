package warehouse.domain.users;

/**
 * Gestor Logístico
 * Responsável por registar encomendas e aprovar ajustes de stock
 * Casos de uso: UC09, UC13
 */
public class GestorLogistico extends Utilizador {

    private boolean ativo;
    private String departamento;

    public GestorLogistico(Long id, String primeiroNome, String ultimoNome, String email,
                           String nomeUtilizador, String password, boolean ativo, String departamento) {
        super(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, "GestorLogistico");
        this.ativo = ativo;
        this.departamento = departamento;
    }

    public GestorLogistico(String primeiroNome, String ultimoNome, String email,
                           String nomeUtilizador, String password) {
        this(null, primeiroNome, ultimoNome, email, nomeUtilizador, password, true, "Logística");
    }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}