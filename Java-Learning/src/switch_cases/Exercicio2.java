package switch_cases;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        int placa;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o dígito final da sua placa: ");
        placa = sc.nextInt();

        switch(placa){
            case 1:
            case 2:
                System.out.println("Rodízio na segunda-feira");
                break;
            case 3:
            case 4:
                System.out.println("Rodízio na terça-feira");
                break;
            case 5:
            case 6:
                System.out.println("Rodízio na quarta-feira");
                break;
            case 7:
            case 8:
                System.out.println("Rodízio na quinta-feira");
                break;
            case 9:
            case 10:
                System.out.println("Rodízio na sexta-feira");
                break;
        }
    }
}