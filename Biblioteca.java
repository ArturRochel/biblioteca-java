import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuarios;
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;
    private int id;

   public Biblioteca() {
    this.usuarios = new ArrayList<>();
    this.livros = new ArrayList<>();
    this.emprestimos = new ArrayList<>();
    this.id = 0;
    System.out.println("-------------------------------------------------------------");
    System.out.println("                Sistema Bibibliotecario...");
    System.out.println("------------------------------------------------------------- \n");
   }

   public void cadastrarUsuario(Usuario user) {
        this.usuarios.add(user);
   }

   public void cadastrarLivro(Livro livro) {
    this.livros.add(livro);
   }

   public void cadastrarEmprestimo(Emprestimo emprestimo) {
    this.emprestimos.add(emprestimo);
   }

   public int incrementarId() {
    this.id = id+1;
    return id;
   }

   public void realizarEmprestimo(Usuario usuario, Livro livro) {
    if(livro.getQuantidade() <= 0) {
        System.out.println("Todas as unidades do livro " + livro.getTitulo() + " estão sob empréstimo. \n");
        return;
    } else {
        Emprestimo emprestado = new Emprestimo(this.id, usuario, livro);
        this.emprestimos.add(emprestado);
        System.out.println("ID do Empréstimo: " + this.id);
        System.out.println("Emprestimo de " + livro.getTitulo() + " feito para " + usuario.getNome() + "\n");
        this.incrementarId();
        return ;
    }
   }

   public void devolverLivro(Usuario user, Livro livro) {
    for(int i=0; i<emprestimos.size(); i++) {
        Emprestimo consultaEmprestimo = emprestimos.get(i);
        if(user == consultaEmprestimo.getUsuario() && livro == consultaEmprestimo.getLivro()) {
            emprestimos.get(i).devolverLivro();
            System.out.println("Livro devolvido \n");
            return;
        }
    }
    System.out.println("Nenhum empréstimo encontrada para esse usuário e livro \n");
   }

   public void emprestimosPendentes() {
    System.out.println("-------------- Lista de Empréstimos Pendentes ---------------- \n");
    for(int i = 0; i<emprestimos.size(); i++) {
        if(emprestimos.get(i).getDataDevolucao() == null) {
            System.out.println(emprestimos.get(i));
        }
    }
   }
}
