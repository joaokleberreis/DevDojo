package POO.domain;

public class Conversor {
    private double minutos;
    private double horas;
    private int metros;
    private double quilometros;

    public void imprimir(double minutosHora, double metrosKm){
        System.out.printf("Minutos: %.2f%n", this.minutos);
        System.out.println("Metros: " + this.metros);
        System.out.println();

        System.out.printf("Conversor de minutos/hora: %.2f (Hora).%n", minutosHora);
        System.out.println("Conversor de metros/quilômetros: " + metrosKm + " (KM).");
    }

    public double converter(double minutos){
        this.minutos = minutos;
        return this.horas = minutos/60;
    }

    public double converter(int metros){
        this.metros = metros;
        return this.quilometros = metros/1000.0;
    }

    public void setMinutos(double minutos){
        this.minutos = minutos;
    }

    public double getMinutos(){
        return this.minutos;
    }

    public void setHoras(double horas){
        this.horas = horas;
    }

    public double getHoras(){
        return this.horas;
    }

    public int getMetros() {
        return metros;
    }

    public void setMetros(int metros) {
        this.metros = metros;
    }

    public double getQuilometros() {
        return quilometros;
    }

    public void setQuilometros(double quilometros) {
        this.quilometros = quilometros;
    }
}
