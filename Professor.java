public class Professor extends Usuario {
    public Professor(String nome, String curso, int matricula) {
        super(nome, curso, matricula);
    }

    public int getPrazoDias() {
        return 14;
    }
}
