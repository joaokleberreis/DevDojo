package POO.test;

import POO.domain.Livro;

public class LivroTest01 {
    public static void main(String[] args) {
        Livro livro = new Livro("Hábitos Atômicos","Alta Books" , "James Clear",  320);
        Livro livro02 = new Livro("Entendendo algoritmos", "Aditya Bhargava");

        livro.imprimir();

        System.out.println("Livro: " + livro02.getNome());
        System.out.println("Autor: " + livro02.getAutor());
    }
}
