package POO.test;

import POO.domain.Pessoa;

public class PessoaTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Bruce";
        pessoa.idade = 30;

        pessoa.alterarIdade(pessoa);

        verificar(pessoa.idade == 25, "O método alterou a idade para 25");
        System.out.println("Todos os testes da Pessoa passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
        System.out.println("APROVADO: " + mensagem);
    }
}
