package POO.domain;

public class Calculadora {
    public int somaVarargs(int... numeros){
        int soma = 0;
        for (int num : numeros){
            soma += num;
        }
        return(soma);
    }
}
