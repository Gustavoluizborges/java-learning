package metodos;

import java.util.Scanner;

public class Exercicio1 {
    public static void calcularConsumo(double kmInicial, double kmFinal, double litros, double precoLitro) {
        double distancia = kmFinal - kmInicial;
        double consumoMedio = distancia / litros;
        double valorGasto = litros * precoLitro;

        System.out.println("Distância percorrida: " + distancia + " km");
        System.out.println("Consumo médio: " + consumoMedio + " km/l");
        System.out.println("Valor gasto: R$ " + valorGasto);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quilometragem inicial: ");
        double kmInicial = sc.nextDouble();

        System.out.print("Digite a quilometragem final: ");
        double kmFinal = sc.nextDouble();

        System.out.print("Digite a quantidade de litros gastos: ");
        double litros = sc.nextDouble();

        System.out.print("Digite o preço do litro: ");
        double precoLitro = sc.nextDouble();

        calcularConsumo(kmInicial, kmFinal, litros, precoLitro);
    }
}
