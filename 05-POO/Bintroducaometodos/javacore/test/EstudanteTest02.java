package Bintroducaometodos.javacore.test;

import Bintroducaometodos.javacore.domain.Estudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();

        estudante01.nome = "Bruce";
        estudante01.idade = 30;
        estudante01.sexo = 'M';

        estudante02.nome = "Gordon";
        estudante02.idade = 50;
        estudante02.sexo = 'M';

        estudante01.imprime();

        System.out.println("---------------------------------");

        estudante02.imprime();
    }
}
