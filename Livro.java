public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private int quantidade;

    public Livro(String titulo, String autor, int ano, int quantidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.quantidade = quantidade;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getAno() {
        return this.ano;
    }

    public int decrementarEstoque() {
        this.quantidade = quantidade - 1;
        return quantidade;
    }

    public int incrementarEstoque() {
        this.quantidade = quantidade + 1;
        return quantidade;
    }
}
