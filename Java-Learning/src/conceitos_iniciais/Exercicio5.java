package conceitos_iniciais;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        int horas, minutos, conversaoMinutos;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite as horas: ");
        horas = sc.nextInt();
        System.out.println("Digite os minutos: ");
        minutos = sc.nextInt();

        conversaoMinutos = horas * 60 + minutos;
        
        System.out.printf("Minutos desde o início do dia: " + conversaoMinutos);
    }
}