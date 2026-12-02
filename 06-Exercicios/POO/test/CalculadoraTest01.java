package POO.test;

import POO.domain.Calculadora;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        verificar(calculadora.somaVarargs() == 0, "Soma sem argumentos");
        verificar(calculadora.somaVarargs(5) == 5, "Soma de um argumento");
        verificar(calculadora.somaVarargs(1, 2, 3) == 6, "Soma de três argumentos");
        verificar(calculadora.somaVarargs(1, 2, 3, 4, 5) == 15,
                "Soma de cinco argumentos");

        System.out.println("Todos os testes da Calculadora passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
        System.out.println("APROVADO: " + mensagem);
    }
}
