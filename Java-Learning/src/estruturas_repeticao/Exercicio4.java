package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;

        System.out.println("Digite valores reais (0 para encerrar):");

        double valor = sc.nextDouble();

        if (valor == 0) {
            System.out.println("Nenhum valor válido foi digitado.");
            return;
        }

        double menor = valor;

        while (valor != 0) {

            if (valor > 0) {
                positivos++;
            } else {
                negativos++;
            }

            if (valor < menor) {
                menor = valor;
            }

            valor = sc.nextDouble(); // lê o próximo
        }

        System.out.println("\nRESULTADOS:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Menor valor digitado: " + menor);

    }


}