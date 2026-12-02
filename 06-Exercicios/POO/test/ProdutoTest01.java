package POO.test;

import POO.domain.Produto;

public class ProdutoTest01 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Notebook";

        produto.atualizarProdutos("Mouse");

        verificar("Mouse".equals(produto.nome),
                "O atributo nome foi atualizado pelo método");

        System.out.println("Todos os testes do Produto passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
        System.out.println("APROVADO: " + mensagem);
    }
}
