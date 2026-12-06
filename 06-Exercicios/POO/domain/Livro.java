package POO.domain;

public class Livro {
    private String nome;
    private String editora;
    private String autor;
    private int paginas;

    public Livro (String nome, String editora, String autor, int paginas ){
        if (nome == null || nome.isEmpty()) {
            System.out.println("Nome inválido!");
        }
        this.nome = nome;
        this.editora = editora;
        this.autor = autor;
        this.paginas = paginas;

    }

    public Livro(String nome, String autor){
        if (nome == null || nome.isEmpty()) {
            System.out.println("Nome inválido!");
        }
        this.nome = nome;
        this.autor = autor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void imprimir(){
        System.out.println("Livro: " + this.nome);
        System.out.println("Editora: " + this.editora);
        System.out.println("Autor: " + this.autor);
        System.out.println("Páginas: " + this.paginas);
        System.out.println();
    }
}
