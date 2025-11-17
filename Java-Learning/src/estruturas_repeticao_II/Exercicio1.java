package estruturas_repeticao_II;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int quantidade = 0;
        double maior = Double.MIN_VALUE;

        double valor;

        System.out.println("Digite valores reais (0 encerra):");

        do {
            valor = sc.nextDouble();

            if (valor != 0) {
                soma += valor;
                quantidade++;

                if (valor > maior) {
                    maior = valor;
                }
            }

        } while (valor != 0);

        if (quantidade == 0) {
            System.out.println("Nenhum valor foi digitado.");
        } else {
            double media = soma / quantidade;

            System.out.println("\nRESULTADOS:");
            System.out.println("Média dos valores: " + media);
            System.out.println("Maior valor: " + maior);
        }
    }
}