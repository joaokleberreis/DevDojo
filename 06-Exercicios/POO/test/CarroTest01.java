package POO.test;

import POO.domain.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.modelo = "Civic";
        carro01.placa = "1VBA-3HC";
        carro01.ano = 2020;

        verificar("Civic".equals(carro01.modelo), "Modelo inicial");
        verificar("1VBA-3HC".equals(carro01.placa), "Placa");
        verificar(carro01.ano == 2020, "Ano");

        Carro carro02 = carro01;
        carro02.modelo = "Fusca";

        verificar(carro01 == carro02, "As duas variáveis apontam para o mesmo objeto");
        verificar("Fusca".equals(carro01.modelo),
                "Alteração pela segunda referência afeta o mesmo objeto");

        System.out.println("Todos os testes do Carro passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
        System.out.println("APROVADO: " + mensagem);
    }
}
