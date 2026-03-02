package model;
public class Aluno {

    //Atributos
    private String nome;
    private int idade;
    private float notaFinal;


    public Aluno() {
    }

    // parametro
    public Aluno(String nome, int idade, float notaFinal) {
        this.nome = nome;
        this.idade = idade;
        this.notaFinal = notaFinal;
    }

    public String verificarAprovacao() {
        if (notaFinal >= 6.0) {
            return "Aluno aprovado";
        } else {
            return "Aluno reprovado";
        }
    }

    // GGet Set

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(float notaFinal) {
        this.notaFinal = notaFinal;
    }

    //toString

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", notaFinal=" + notaFinal +
                '}';
    }
}