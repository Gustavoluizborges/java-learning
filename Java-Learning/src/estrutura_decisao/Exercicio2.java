package aula4;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String turno;
        double totalHoras, valorFinal;

        System.out.println("Digite seu turno -> N - Noturno \n D -> Diurno");
        turno = sc.next().toUpperCase();
        System.out.println("Digite a quantidade de horas trabalhadas: ");
        totalHoras = sc.nextDouble();

        if(turno == "N" && totalHoras > 0){
            valorFinal = totalHoras * 45;
        }else{
            valorFinal = totalHoras * 37.50;
        }
            System.out.println("O valor total das suas horas trabalhadas é: " + valorFinal);
    }
}