package POO.test;

import POO.domain.Funcionario;

public class FuncionarioTest {
    public static void main(String[] args) {

        Funcionario funcionario01 = new Funcionario();

        funcionario01.nome = "Bruce";
        funcionario01.idade = 20;

        double media = funcionario01.mediaSalario(2000, 5000, 10000);

        funcionario01.imprimir(media, 2000, 5000, 10000);
    }
}