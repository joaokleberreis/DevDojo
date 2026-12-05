package Bintroducaometodos.javacore.test;

import Bintroducaometodos.javacore.domain.Pessoa;

public class PessoaTest01 {
    public static void main (String[] args){
        Pessoa pessoa = new Pessoa();

        pessoa.setNome("Bruce");
        pessoa.setIdade(35);

        pessoa.imprime();
    }
}
