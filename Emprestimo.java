import java.time.*;
public class Emprestimo {
    private int id;
    private LocalDate data_emprestimo;
    private LocalDate data_prevista;
    private LocalDate data_devolucao;
    private Usuario usuario;
    private Livro livro;

    public Emprestimo(int id, Usuario usuario, Livro livro) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.livro.decrementarEstoque();
        this.data_emprestimo = LocalDate.now();
        this.data_prevista = data_emprestimo.plusDays(usuario.getPrazoDias());
        this.data_devolucao = null;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public Livro getLivro() {
        return this.livro;
    }

    public void devolverLivro(){
        this.data_devolucao = LocalDate.now();
        this.livro.incrementarEstoque();
    }

    public LocalDate getDataDevolucao() {
        return this.data_devolucao;
    }

    public int getId(){
        return this.id;
    }

    public String toString() {
        String mensagem = "Usuário: " + this.usuario.getNome() + "\n" +
            "Livro: " + this.livro.getTitulo() + "\n" +
            "Data de empréstimo: " + this.data_emprestimo + "\n" +
            "Data prevista de devolução: " + this.data_prevista + "\n"
        ;
        return mensagem;
    }

}

// Precisa verificar a quantidade de livros antes de realizar o empréstimo
// Armazenar os empréstimos que foram feitos
// Puxar a quantiade de dias para exibir o prazo final conforme usuario