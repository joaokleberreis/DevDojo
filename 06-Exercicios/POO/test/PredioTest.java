package POO.test;

import POO.domain.CirculoPredio;
import POO.domain.Predio;

public class PredioTest {
    public static void main(String[] args){
        Predio predio01 = new Predio();
        CirculoPredio predio02 = new CirculoPredio();

        predio01.setNome("Torre Wayne");
        predio01.setAndares(30);
        predio01.setApartamentos(150);
        predio01.setAreaConstruida(20000);
        predio01.setAreaDeDiferentesEspacos(6500);

        predio02.setRaio(5);

        double areaQuadrado = predio01.calcularArea(5);
        double areaRetangulo = predio01.calcularArea(10, 100);
            double areaCirculo = predio01.calcularArea(predio02);

        predio01.imprime( areaQuadrado, areaRetangulo, areaCirculo);
    }
}
