package conceitos_iniciais;
import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        double numero, triplo;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número: ");
        numero = sc.nextDouble();

        triplo = numero * 3;

        System.out.println("O triplo de  " + numero + " é: " + triplo); 
    }
}