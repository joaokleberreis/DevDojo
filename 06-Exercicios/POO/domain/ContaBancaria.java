package POO.domain;

public class ContaBancaria {
    private String nome;
    private double saldo;

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.saldo);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0){
            System.out.println("Operação inválida!");
            return;
        }
        this.saldo = saldo;
    }

    public double getSaldo() {
        return this.saldo;
    }
}
