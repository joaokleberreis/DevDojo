package POO.domain;

public class Funcionario {
    public String nome;
    public int idade;

    public void imprimir(double media, double... salarios) {
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);

        System.out.println("Salários:");

        for (double salario : salarios) {
            System.out.printf("R$ %.2f%n", salario);
        }

        System.out.printf("Média Salarial: R$ %.2f%n", media);
    }

    public double mediaSalario(double... salarios) {
        if (salarios.length == 0) {
            return 0;
        }

        double soma = 0;

        for (double salario : salarios) {
            soma += salario;
        }

        return soma / salarios.length;
    }
}