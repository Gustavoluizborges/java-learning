package atividades;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        double valorProduto, valorDesconto, valorFinal;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor do produto: ");
        valorProduto = sc.nextDouble();

        valorDesconto = valorProduto / 10;
        valorFinal = (valorDesconto - valorProduto) * -1;

        System.out.println("O valor do produto com desconto é: R$ " + valorFinal);
    }
}