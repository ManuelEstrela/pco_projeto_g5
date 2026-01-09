package warehouse.domain.users;

/**
 * Administrador do sistema
 * Responsável por gerir utilizadores, fornecedores, produtos, lojas e localizações
 * Casos de uso: UC02, UC03, UC05, UC17, UC18, UC19, UC20, UC22, UC23
 */
public class Administrador extends Utilizador {

    public Administrador(Long id, String primeiroNome, String ultimoNome, String email,
                         String nomeUtilizador, String password) {
        super(id, primeiroNome, ultimoNome, email, nomeUtilizador, password, "Administrador");
    }

    public Administrador(String primeiroNome, String ultimoNome, String email,
                         String nomeUtilizador, String password) {
        super(primeiroNome, ultimoNome, email, nomeUtilizador, password, "Administrador");
    }
}