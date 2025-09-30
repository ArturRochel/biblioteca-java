public class Aluno extends Usuario{
    public Aluno(String nome, String curso, int matricula) {
        super(nome, curso, matricula);
    }

    public int getPrazoDias() {
        return 7;
    }
}
