package warehouse.domain.products;

/**
 * Fornecedor de produtos
 * Representa as empresas que fornecem produtos ao armazém
 * Referenciado nos casos de uso: UC03, UC04, UC07, UC19, UC20
 */
public class Fornecedor {
    private Long id;
    private String nome;
    private String contactoLogistico; // Email do contacto
    private String nif;
    private String telefone;
    private int prazoEntregaMedio; // em dias
    private boolean ativo;

    /**
     * Construtor completo
     */
    public Fornecedor(Long id, String nome, String contactoLogistico, String nif,
                      String telefone, int prazoEntregaMedio, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.contactoLogistico = contactoLogistico;
        this.nif = nif;
        this.telefone = telefone;
        this.prazoEntregaMedio = prazoEntregaMedio;
        this.ativo = ativo;
    }

    /**
     * Construtor simplificado - para criação de novos fornecedores
     * Corresponde à operação fornecerDados(nome, email, telefone) do UC03
     */
    public Fornecedor(String nome, String contactoLogistico, String telefone) {
        this(null, nome, contactoLogistico, null, telefone, 0, true);
    }

    // Getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getContactoLogistico() { return contactoLogistico; }
    public String getNif() { return nif; }
    public String getTelefone() { return telefone; }
    public int getPrazoEntregaMedio() { return prazoEntregaMedio; }
    public boolean isAtivo() { return ativo; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setContactoLogistico(String contactoLogistico) { this.contactoLogistico = contactoLogistico; }
    public void setNif(String nif) { this.nif = nif; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setPrazoEntregaMedio(int prazoEntregaMedio) { this.prazoEntregaMedio = prazoEntregaMedio; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    /**
     * Atualiza os dados do fornecedor
     * Corresponde à operação alterarDados() do UC19
     */
    public void atualizarDados(String nome, String email, String telefone) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
        if (email != null && !email.isEmpty()) {
            this.contactoLogistico = email;
        }
        if (telefone != null && !telefone.isEmpty()) {
            this.telefone = telefone;
        }
    }

    /**
     * Verifica se o fornecedor pode ser removido
     */
    public boolean podeSerRemovido() {
        // Lógica será implementada no controller verificando dependências
        return ativo;
    }

    @Override
    public String toString() {
        return String.format("%s - %s | Tel: %s%s",
                nome, contactoLogistico, telefone,
                ativo ? "" : " [INATIVO]");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fornecedor that = (Fornecedor) obj;
        return nome != null && nome.equals(that.nome);
    }

    @Override
    public int hashCode() {
        return nome != null ? nome.hashCode() : 0;
    }
}