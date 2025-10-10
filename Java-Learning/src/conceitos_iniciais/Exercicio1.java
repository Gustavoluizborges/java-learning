package conceitos_iniciais;

import java.util.Scanner;


public class Exercicio1 {
    public static void main(String[] args) {
        double consumoMedio, distaciaPercorrida, quantidadeLitros;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a distância percorrida (em kilômetros): ");
        distaciaPercorrida = sc.nextDouble();
        System.out.println("Digite a quantidade de combustível consumida (em litros): ");
        quantidadeLitros = sc.nextDouble();

        consumoMedio = distaciaPercorrida / quantidadeLitros;

        System.out.println("Consumo médio do veículo: " + consumoMedio);
    }
}
