package Bintroducaometodos.javacore.test;

import Bintroducaometodos.javacore.domain.Calculadora;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        calculadora.somaDoisNumeros();

        calculadora.subtraiDoisNumeros();

        calculadora.multiplicaDoisNumeros(10,2);

        double result = calculadora.divideDoisNumeros(20,2);
        System.out.printf("Divisão:  %.2f%n", result);

        System.out.println("Divisão : " + calculadora.divideDoisNumeros2(20,0));

        System.out.println("-----------------------------------");

        calculadora.imprimeDivisaoDeDoisNumeros(86,5);


    }
}
