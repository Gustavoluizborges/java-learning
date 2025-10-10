package operadores;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        double altura, base, area;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a altura em metros: ");
        altura = sc.nextDouble();
        System.out.println("Digite a base em metros: ");
        base = sc.nextDouble();

        area = (base * altura) / 2;

        System.out.println("A área do triângulo é: " + area + "m²");
    }
}