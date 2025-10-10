package operadores;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        int numero1, numero2, resto;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro valor: ");
        numero1 = sc.nextInt();
        System.out.println("Digite o segundo valor: ");
        numero2 = sc.nextInt();

        resto = numero1 % numero2;

        System.out.println("O resto da divisão é: " + resto);
    }
}