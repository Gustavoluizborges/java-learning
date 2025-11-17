package metodos;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double PRECO_TELHEIRO = 1.05;
        final double PRECO_QUADRADO = 0.51;

        System.out.print("Digite a quantidade de pregos telheiro vendidos: ");
        int qtdTelheiro = sc.nextInt();

        System.out.print("Digite a quantidade de pregos quadrado vendidos: ");
        int qtdQuadrado = sc.nextInt();

        double totalTelheiro = qtdTelheiro * PRECO_TELHEIRO;
        double totalQuadrado = qtdQuadrado * PRECO_QUADRADO;
        double totalArrecadado = totalTelheiro + totalQuadrado;

        double comissao = totalArrecadado * 0.10;

        System.out.println("Total arrecadado: R$ " + totalArrecadado);
        System.out.println("Valor da comissão (10%): R$ " + comissao);
    }
}
