package libs;

public class Aluno {
    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;

    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0;
        this.nota2 = 0;
    }

    public void matricular() {
        this.matriculado = true;
    }

    public void cancelarMatricula() {
        if (this.matriculado) {
            this.matriculado = false;
            System.out.println(Cores.verde + "A matricula de " + this.nome + " foi cancelada com sucesso!" + Cores.branco);
        } else {
            System.out.println(Cores.azul + "O aluno " + this.nome + " não está matriculado em nenhum curso." + Cores.branco);
        }
    }

    public void cadastrarNotas(double nota1, double nota2) {
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (this.nota1 + this.nota2) / 2;
    }

    public void verificarAprovacao() {
        if (this.calcularMedia() >= 7) {
            System.out.println(Cores.verde + "O aluno está Aprovado!" + Cores.branco);
        } else {
            System.out.println(Cores.azul + "O aluno está Reaprovado" + Cores.branco);
        }
    }

    public void verificarMaioridade() {
        if (this.idade >= 18) {
            System.out.println("O aluno é maior de idade");
        } else {
            System.out.println("O aluno é menor de idade");
        }
    }

    public void exibirInformações() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
        System.out.println("Nota1: " + this.nota1);
        System.err.println("Nota2: " + this.nota2);
        System.out.println("Media: " + this.calcularMedia());
    }

    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public String getCurso() {
        return this.curso;
    }
    
    public boolean getMatriculado() {
        return this.matriculado;
    }

    public double getNota1() {
        return this.nota1;
    }

    public double getNota2() {
        return this.nota2;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setMatriculado(boolean matriculado) {
        this.matriculado = matriculado;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
}