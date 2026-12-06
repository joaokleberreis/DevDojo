package POO.domain;

public class Predio {
    private String nome;
    private int andares;
    private int apartamentos;
    private double areaConstruida;
    private double areaDeDiferentesEspacos;

    public void imprime(double areaQuadrado, double areaRetangulo, double areaCirculo) {
        System.out.println("Nome: " + this.nome);
        System.out.println("Andares: " + this.andares);
        System.out.println("Apartamentos: " + this.apartamentos);
        System.out.printf("Área construída: %.2f%n", this.areaConstruida);
        System.out.printf("Diferentes espaços: %.2f%n", this.areaDeDiferentesEspacos);

        System.out.println(); // Linha em branco para separar os cálculos

        System.out.printf("Quadrado: %.2f%n", areaQuadrado);
        System.out.printf("Retângulo: %.2f%n", areaRetangulo);
        System.out.printf("Círculo: %.2f%n", areaCirculo);

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAndares() {
        return andares;
    }

    public void setAndares(int andares) {
        this.andares = andares;
    }

    public int getApartamentos() {
        return apartamentos;
    }

    public void setApartamentos(int apartamentos) {
        this.apartamentos = apartamentos;
    }

    public double getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(double areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public double getAreaDeDiferentesEspacos() {
        return areaDeDiferentesEspacos;
    }

    public void setAreaDeDiferentesEspacos(double areaDeDiferentesEspacos) {
        this.areaDeDiferentesEspacos = areaDeDiferentesEspacos;
    }

    public double calcularArea(double lado) {
        return lado * lado;
    }

    public double calcularArea(double base, double altura) {
        return base * altura;
    }

    public double calcularArea(CirculoPredio circulo) {
        return Math.PI * (circulo.getRaio() * circulo.getRaio());
    }
}


