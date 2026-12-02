package Bintroducaometodos.javacore.test;

import Bintroducaometodos.javacore.domain.Calculadora;

public class CalculadoraTest03 {
    public static void main(String[] args){
        Calculadora calculadora = new Calculadora();
        int [] numeros = {1,2,3,4,5};

        calculadora.arraySoma(numeros);
        calculadora.arrayVarargs(1,2,3,5,6,7,8);
    }
}
