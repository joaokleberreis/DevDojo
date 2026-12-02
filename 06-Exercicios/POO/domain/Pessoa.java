package POO.domain;

public class Pessoa {
    public String nome;
    public int idade;

    public void alterarIdade(Pessoa pessoa){
        pessoa.idade = 25;
        System.out.println(pessoa.idade);
    }
}
