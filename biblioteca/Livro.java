public class Livro {
    private String titulo, autor, editora, status;
    private int paginas;

    public Livro(String titulo, String autor, String editora, int paginas) {
        setTitulo(titulo);
        setAutor(autor);
        setEditora(editora);
        setStatus("Disponível");
        setPaginas(paginas);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditora() {
        return editora;
    }

    public int getPaginas() {
        return paginas;
    }

    public String getStatus() {
        return status;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
