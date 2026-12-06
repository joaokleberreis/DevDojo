package Dconstrutores.javacore.test;


import Dconstrutores.javacore.domain.Anime;

public class AnimeTest01 {
    public static void main(String[] args) {
        Anime anime = new Anime("Naruto - 2", "TV", 12, "Drama");

        anime.imprime();
    }
}
