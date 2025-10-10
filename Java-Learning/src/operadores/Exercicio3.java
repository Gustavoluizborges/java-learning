package operadores;
import java.util.Scanner;


public class Exercicio3 {
    public static void main(String[] args) {
        double ladoA, ladoB, hipotenusa;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor do lado A: ");
        ladoA = sc.nextDouble();
        System.out.println("Digite o valor do lado B: ");
        ladoB = sc.nextDouble();

        hipotenusa = Math.sqrt((ladoA*ladoA) + (ladoB*ladoB));

        System.out.printf("Para fechar completamente o triângulo desejado, ele irá precisa de: %.2f", hipotenusa);
    }
}