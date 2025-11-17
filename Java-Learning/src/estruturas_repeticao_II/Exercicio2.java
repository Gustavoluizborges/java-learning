package estruturas_repeticao_II;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;
        double menor = 0;
        boolean primeiroValor = true;

        double valor;

        System.out.println("Digite valores reais (0 encerra):");

        do {
            valor = sc.nextDouble();

            if (valor != 0) {
                if (valor > 0) {
                    positivos++;
                } else {
                    negativos++;
                }
                if (primeiroValor) {
                    menor = valor;
                    primeiroValor = false;
                } else if (valor < menor) {
                    menor = valor;
                }
            }

        } while (valor != 0);

        if (primeiroValor) {
            System.out.println("Nenhum valor válido foi digitado.");
        } else {
            System.out.println("\nRESULTADOS:");
            System.out.println("Positivos: " + positivos);
            System.out.println("Negativos: " + negativos);
            System.out.println("Menor valor: " + menor);
        }
    }
}
