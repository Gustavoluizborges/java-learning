package conceitos_iniciais;
import java.util.Scanner;


public class Exercicio2 {
    public static void main(String[] args) {
        double numero1, numero2, total;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro numero: ");
        numero1 = sc.nextDouble();
        System.out.println("Digite o segundo número: ");
        numero2 = sc.nextDouble();

        total = numero1 + numero2;

        System.out.println("Total " + total); 
    }
}