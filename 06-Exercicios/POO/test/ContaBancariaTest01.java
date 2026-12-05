package POO.test;

import POO.domain.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args){
        ContaBancaria conta = new ContaBancaria();

        conta.setNome("Bruce");
        conta.setSaldo(-500);
        conta.imprime();
    }
}
