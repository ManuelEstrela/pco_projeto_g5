package warehouse.domain.orders;

/**
 * Loja
 * Representa uma loja que recebe encomendas do armazém
 * Referenciado nos casos de uso: UC09, UC22
 */
public class Loja {
    private Long id;
    private String codigo;
    private String nome;
    private String morada;
    private String contacto;
    private String email;
    private boolean ativa;

    /**
     * Construtor completo
     */
    public Loja(Long id, String codigo, String nome, String morada,
                String contacto, String email, boolean ativa) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.morada = morada;
        this.contacto = contacto;
        this.email = email;
        this.ativa = ativa;
    }

    /**
     * Construtor simplificado - para criar nova loja
     * Corresponde à operação fornecerDados() do UC22
     */
    public Loja(String codigo, String nome, String morada) {
        this(null, codigo, nome, morada, null, null, true);
    }

    // Getters
    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getMorada() { return morada; }
    public String getContacto() { return contacto; }
    public String getEmail() { return email; }
    public boolean isAtiva() { return ativa; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setNome(String nome) { this.nome = nome; }
    public void setMorada(String morada) { this.morada = morada; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    public void setEmail(String email) { this.email = email; }
    public void setAtiva(boolean ativa) { this.ativa = ativa; }

    /**
     * Atualiza os dados da loja
     * Corresponde à operação editarLoja() do UC22
     */
    public void atualizarDados(String codigo, String nome, String morada) {
        if (codigo != null && !codigo.isEmpty()) {
            this.codigo = codigo;
        }
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
        if (morada != null && !morada.isEmpty()) {
            this.morada = morada;
        }
    }

    /**
     * Verifica se a loja pode ser removida
     */
    public boolean podeSerRemovida() {
        // Será verificado no controller se tem encomendas associadas
        return ativa;
    }

    /**
     * Desativa a loja
     */
    public void desativar() {
        this.ativa = false;
    }

    /**
     * Ativa a loja
     */
    public void ativar() {
        this.ativa = true;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s%s",
                codigo, nome, morada,
                ativa ? "" : " [INATIVA]");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Loja loja = (Loja) obj;
        return codigo != null && codigo.equals(loja.codigo);
    }

    @Override
    public int hashCode() {
        return codigo != null ? codigo.hashCode() : 0;
    }
}