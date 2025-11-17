package metodos;

import java.util.Scanner;

public class Exercicio9 {
    public static double converteDolar(double valorReais, double cotacaoDolar) {
        return valorReais / cotacaoDolar;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor em reais: R$ ");
        double valorReais = sc.nextDouble();

        System.out.print("Digite a cotação do dólar: R$ ");
        double cotacaoDolar = sc.nextDouble();

        double valorDolar = converteDolar(valorReais, cotacaoDolar);
        System.out.println("Valor em dólar: $" + valorDolar);
    }
}