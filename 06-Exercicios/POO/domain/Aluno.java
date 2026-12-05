package POO.domain;

public class Aluno {
    private String nome;
    private String matricula;
    private double nota;

    public void imprimir() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Matricula: " + this.matricula);
        System.out.printf("Nota: %.2f%n", this.nota);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(String matricula) {

        if (matricula.isBlank()) {
            System.out.println("Matricula inválida!");
            return;
        }
        this.matricula = matricula;
    }

    public void setNota(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida!");
            return;
        }
        this.nota = nota;
    }

    public String getNome() {
        return this.nome;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public double getNota() {
        return this.nota;
    }
}
