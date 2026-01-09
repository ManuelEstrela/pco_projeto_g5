package warehouse.domain.users;

/**
 * Classe base para todos os utilizadores do sistema
 * Representa a hierarquia de utilizadores conforme o modelo de domínio
 */
public abstract class Utilizador {
    private Long id;
    private String primeiroNome;
    private String ultimoNome;
    private String email;
    private String nomeUtilizador;
    private String password;
    private String papel;

    /**
     * Construtor completo para utilizador
     */
    public Utilizador(Long id, String primeiroNome, String ultimoNome, String email,
                      String nomeUtilizador, String password, String papel) {
        this.id = id;
        this.primeiroNome = primeiroNome;
        this.ultimoNome = ultimoNome;
        this.email = email;
        this.nomeUtilizador = nomeUtilizador;
        this.password = password;
        this.papel = papel;
    }

    /**
     * Construtor sem ID (para criação de novos utilizadores)
     */
    public Utilizador(String primeiroNome, String ultimoNome, String email,
                      String nomeUtilizador, String password, String papel) {
        this(null, primeiroNome, ultimoNome, email, nomeUtilizador, password, papel);
    }

    // Getters
    public Long getId() { return id; }
    public String getPrimeiroNome() { return primeiroNome; }
    public String getUltimoNome() { return ultimoNome; }
    public String getEmail() { return email; }
    public String getNomeUtilizador() { return nomeUtilizador; }
    public String getPassword() { return password; }
    public String getPapel() { return papel; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setPrimeiroNome(String primeiroNome) { this.primeiroNome = primeiroNome; }
    public void setUltimoNome(String ultimoNome) { this.ultimoNome = ultimoNome; }
    public void setEmail(String email) { this.email = email; }
    public void setNomeUtilizador(String nomeUtilizador) { this.nomeUtilizador = nomeUtilizador; }
    public void setPassword(String password) { this.password = password; }
    public void setPapel(String papel) { this.papel = papel; }

    /**
     * Valida as credenciais do utilizador
     * Usado na operação iniciarSessao
     */
    public boolean validarCredenciais(String nomeUtilizador, String password) {
        return this.nomeUtilizador.equals(nomeUtilizador) &&
                this.password.equals(password);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s) - %s", primeiroNome, ultimoNome, nomeUtilizador, papel);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Utilizador that = (Utilizador) obj;
        return nomeUtilizador != null && nomeUtilizador.equals(that.nomeUtilizador);
    }

    @Override
    public int hashCode() {
        return nomeUtilizador != null ? nomeUtilizador.hashCode() : 0;
    }
}