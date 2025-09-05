public class Aluno extends Usuario {
    private String matricula;
    private String curso;
    private int periodo;

    public Aluno(String nome, String email, String matricula, String curso, int periodo) {
        super(nome, email);
        setMatricula(matricula);
        setCurso(curso);
        setPeriodo(periodo);
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getPeriodo() {
        return periodo;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setPeriodo(int periodo) {
        this.periodo = periodo;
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
