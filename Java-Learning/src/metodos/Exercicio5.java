package metodos;

import java.util.Scanner;

public class Exercicio5 {
    public static double calcularVelocidade(double distancia, double tempo) {
        return distancia / tempo;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Objeto " + i + ":");
            System.out.print("Digite a distância percorrida (em metros): ");
            double distancia = sc.nextDouble();

            System.out.print("Digite o tempo gasto (em segundos): ");
            double tempo = sc.nextDouble();

            double velocidade = calcularVelocidade(distancia, tempo);
            System.out.println("Velocidade do objeto " + i + ": " + velocidade + " m/s\n");
        }
    }
}
