public class Main {
    public static void main(String[] args) {
        // Preciso iniciarlizar a biblioteca
    Biblioteca bibliotecaria = new Biblioteca();

    // Cadastrar usuários
    Aluno artur = new Aluno("Artur Rochel", "Tecnologia da Informação", 21);
    Aluno gil = new Aluno("José Gildenilson", "Tecnologia da Informação", 24);
    Professor muller = new Professor("Muller Moreira", "Matemática", 36);
    Professor alan = new Professor("Alan Santana", "Ciência da Computação", 25);
    Aluno beatriz = new Aluno("Ana Beatriz", "Terapia Ocupacional", 18);

    // Cadastrar livros na biblioteca
    Livro pequeno = new Livro("O Pequeno Príncipe", "Antoine", 1943, 5);
    Livro estrelas = new Livro("A Culpa é das Estrelas", "John Green", 2012, 3);
    Livro rico = new Livro("Do Mil ao Milhão", "Thiago Nigro", 2018, 7);
    Livro hobbit = new Livro("O Hobbit", "J. R. R. Tolkien", 1937, 2);
    Livro hamlet = new Livro("Hamlet", "William Shakespeare", 1623, 1);

    // Começar a fazer os empréstimos
    bibliotecaria.realizarEmprestimo(artur, hamlet);
    bibliotecaria.realizarEmprestimo(beatriz, hamlet); // Não vai permitir o empréstimo porque Hamlet possui apenas 1 exemplar
    bibliotecaria.realizarEmprestimo(beatriz, estrelas);
    bibliotecaria.realizarEmprestimo(gil, pequeno);
    bibliotecaria.realizarEmprestimo(muller, rico);
    bibliotecaria.realizarEmprestimo(alan, hobbit);


    // Depois realizar devoluções && Listar empréstimos não devolvidos
    // Listei primeiro as devoluções pendentes para fazer as devoluções e depois listar de novo, para ver as alterações na lista

    bibliotecaria.emprestimosPendentes();

    bibliotecaria.devolverLivro(artur, hamlet);
    bibliotecaria.devolverLivro(alan, hobbit);
    bibliotecaria.devolverLivro(gil, pequeno);

    bibliotecaria.emprestimosPendentes();


    /* 
     * LISTA DE EXCESSÕES
     * o usuário não pode pegar emprestado um livro que não tem estoque disponível
     * também não pode pegar um livro que já tem um imprestimo em aberto
     */
    }
}
