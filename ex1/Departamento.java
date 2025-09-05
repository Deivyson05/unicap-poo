public class Departamento {
    private int codigo;
    private String nome;

    public Departamento(int codigo, String nome){
        setCodigo(codigo);
        setNome(nome);
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setCodigo(int codigo) {
        if (codigo < 0) {
            System.err.print("Não pode ser menor que 0");
            return;
        }
        this.codigo = codigo;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            System.err.print("Não pode ser vazio");
            return;
        }
        this.nome = nome;
    }
}