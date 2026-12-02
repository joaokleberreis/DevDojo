package Bintroducaometodos.javacore.domain;


public class Calculadora {


    public void somaDoisNumeros() {
        System.out.println("Soma: " + (10 + 10));
    }

    public void subtraiDoisNumeros() {
        System.out.println("subtração: " + (30 - 10));
    }

    public void multiplicaDoisNumeros(int num1, int num2) {
        System.out.println("Multiplicação: " + num1 * num2);
    }

    public double divideDoisNumeros(double num1, double num2) {
        if (num2 == 0) {
            return 0;
        }
        return num1 / num2;
    }

    public double divideDoisNumeros2(double num1, double num2) {
        if (num2 == 0) {
            return 0;
        } else {
            return num1 / num2;
        }
    }

    public void imprimeDivisaoDeDoisNumeros(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Não existe divisão por zero!");
            return;
        }
        System.out.printf("Divisão: %.2f%n", num1/num2);
    }

    public void alteraDoisNumeros (int numero1, int numero2){
        numero1 = 99;
        numero2 = 33;
        System.out.println("Dentro do alteraDoisNumeros(método)");
        System.out.println("Numero 1: " + numero1);
        System.out.println("Numero 2: " + numero2);
    }

    public void arraySoma(int[] numeros) {
        int somar = 0;
        for (int num : numeros){
            somar += num;
        }
        System.out.println(somar);
    }

    public void  arrayVarargs (int... numeros){
        int somar = 0;
        for (int num : numeros){
            somar += num;
        }
        System.out.println(somar);
    }

}
