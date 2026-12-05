package POO.test;

import POO.domain.Aluno;

public class AlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.setNome("Wayne");
        aluno.setMatricula("   ");
        aluno.setNota(10D);

        aluno.imprimir();


    }

}
