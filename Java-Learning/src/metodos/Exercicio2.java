package metodos;

import java.util.Scanner;

public class Exercicio2 {
    public static double calcularArea(double lado1, double lado2) {
        return lado1 * lado2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o lado 1 do retângulo: ");
        double lado1 = sc.nextDouble();

        System.out.print("Digite o lado 2 do retângulo: ");
        double lado2 = sc.nextDouble();

        double area = calcularArea(lado1, lado2);
        System.out.println("Área do retângulo: " + area);
    }
}