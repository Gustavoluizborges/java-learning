package metodos;

import java.util.Scanner;

public class Exercicio10 {
    public static void mostrarIMC(double peso, double altura) {
        double imc = peso / (altura * altura);
        System.out.println("IMC: " + imc);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o peso (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Digite a altura (m): ");
        double altura = sc.nextDouble();

        mostrarIMC(peso, altura);
    }
}
