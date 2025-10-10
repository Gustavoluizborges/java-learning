package operadores;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        int numero1, numero2, soma, subtracao, multiplicacao, divisao;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro valor: ");
        numero1 = sc.nextInt();
        System.out.println("Digite o segundo valor: ");
        numero2 = sc.nextInt();

        soma = numero1 + numero2;
        subtracao = numero1 - numero2;
        multiplicacao = numero1 * numero2;
        divisao = numero1 / numero2;

        System.out.println("A soma dos valores é: " + soma);
        System.out.println("A subtração dos valores é: " + subtracao);
        System.out.println("A multiplicação dos valores é: " + multiplicacao);
        System.out.println("A divisão dos valores é: " + divisao);
    }
}