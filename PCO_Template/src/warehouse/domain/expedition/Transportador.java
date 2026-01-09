package warehouse.domain.expedition;

/**
 * Transportador
 * Empresa responsável pelo transporte das expedições
 * Referenciado no caso de uso: UC21
 */
public class Transportador {
    private Long id;
    private String nome;
    private String nif;
    private String contacto;
    private String email;
    private String matriculaVeiculo;
    private boolean ativo;

    /**
     * Construtor completo
     */
    public Transportador(Long id, String nome, String nif, String contacto,
                         String email, String matriculaVeiculo, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.nif = nif;
        this.contacto = contacto;
        this.email = email;
        this.matriculaVeiculo = matriculaVeiculo;
        this.ativo = ativo;
    }

    /**
     * Construtor simplificado
     */
    public Transportador(String nome, String contacto, String email) {
        this(null, nome, null, contacto, email, null, true);
    }

    // Getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getNif() { return nif; }
    public String getContacto() { return contacto; }
    public String getEmail() { return email; }
    public String getMatriculaVeiculo() { return matriculaVeiculo; }
    public boolean isAtivo() { return ativo; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setNif(String nif) { this.nif = nif; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    public void setEmail(String email) { this.email = email; }
    public void setMatriculaVeiculo(String matriculaVeiculo) { this.matriculaVeiculo = matriculaVeiculo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    @Override
    public String toString() {
        return String.format("%s - %s%s",
                nome, contacto,
                ativo ? "" : " [INATIVO]");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Transportador that = (Transportador) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}