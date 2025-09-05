public class Professor extends Usuario {
    private String ocupacao;
    public Professor(String nome, String email, String ocupacao) {
        super(nome, email);
        setOcupacao(ocupacao);
    }

    public void setOcupacao(String ocupacao) {
        this.ocupacao = ocupacao;
    }

    public String getOcupacao() {
        return ocupacao;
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
