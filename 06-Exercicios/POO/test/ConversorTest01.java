package POO.test;

import POO.domain.Conversor;

public class ConversorTest01 {
    public static void main(String[] args) {
        Conversor conversor = new Conversor();

        double minutosHora = conversor.converter(90.00);
        double metrosKm = conversor.converter(2500);

        conversor.imprimir(minutosHora, metrosKm);

    }
}
