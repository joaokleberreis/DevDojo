package Csobrecargametodos.javacore.test;

import Csobrecargametodos.javacore.domain.Anime;

public class AnimeTest01 {
    public static void main(String[] args) {
        Anime anime = new Anime();

        anime.init("Naruto - 2", "TV", 12, "Drama");
        anime.imprime();
    }
}
