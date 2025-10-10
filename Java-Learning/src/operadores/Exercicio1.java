package operadores;
import java.util.Scanner;


public class Exercicio1 {
    public static void main(String[] args) {
        double raio, altura, volume, PI;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o raio: ");
        raio = sc.nextDouble();
        System.out.println("Digite a altura em metros: ");
        altura = sc.nextDouble();
        PI = 3.14;

        volume = altura * PI * (raio * raio);

        System.out.println("O volume do cilindro é: " + volume + "m³");
    }
}