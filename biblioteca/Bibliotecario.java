public class Bibliotecario extends Usuario{
    private String senha, idBibliotecario;

    public Bibliotecario(String nome, String email, String senha, String idBibliotecario) {
        super(nome, email);
        setIdBibliotecario(idBibliotecario);
        setSenha(senha);
    }

    public String getIdBibliotecario() {
        return idBibliotecario;
    }
    public void setIdBibliotecario(String idBibliotecario) {
        this.idBibliotecario = idBibliotecario;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }


    public String getNome() {
        return super.getNome();
    }

    public String getEmail() {
        return super.getEmail();
    }

    public void setNome(String nome) {
        super.setNome(nome);
    }

    public void setEmail(String email) {
        super.setEmail(email);
    }
}
