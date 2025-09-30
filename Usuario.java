abstract public class Usuario {
    private int matricula;
    private String nome;
    private String curso;

    public Usuario(String nome, String curso, int matricula) {
        this.nome = nome;
        this.curso = curso;
        this.matricula = matricula;
    }

    public String getNome() {
        return this.nome;
    }
    public String getCurso() {
        return this.curso;
    }
    public int getMatricula() {
        return this.matricula;
    }
    public abstract int getPrazoDias();
}
