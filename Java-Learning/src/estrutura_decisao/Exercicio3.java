package aula4;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        double valorBolsa, tempoEstagio;
        Scanner sc = new Scanner (System.in);
        System.out.println("Digite o valor da sua bolsa: ");
        valorBolsa = sc.nextDouble();
        System.out.println("Digite o seu tempo de estágio: ");
        tempoEstagio = sc.nextDouble();

        if(valorBolsa >= 750 && valorBolsa <= 950 && tempoEstagio >= 2){
            System.out.println("Participará do treinamento");
        }else{
            System.out.println("Inválido para treinamento");
        }
    }
}
