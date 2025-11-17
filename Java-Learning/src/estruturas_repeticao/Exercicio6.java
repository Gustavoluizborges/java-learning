package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int qtdHomens = 0, qtdMulheres = 0;
        double somaHomens = 0, somaMulheres = 0;

        System.out.println("Digite o sexo (M/F). Digite X para encerrar.");

        while (true) {
            System.out.print("Sexo: ");
            String sexo = sc.next().toUpperCase();

            if (sexo.equals("X")) {
                break;
            }

            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            if (sexo.equals("M")) {
                qtdHomens++;
                somaHomens += altura;
            } else if (sexo.equals("F")) {
                qtdMulheres++;
                somaMulheres += altura;
            } else {
                System.out.println("Sexo inválido! Digite apenas M, F ou X.");
            }
        }

        System.out.println("\n=== RESULTADOS ===");

        if (qtdHomens > 0) {
            System.out.println("Altura média dos homens: " + (somaHomens / qtdHomens));
        } else {
            System.out.println("Nenhum homem registrado.");
        }

        if (qtdMulheres > 0) {
            System.out.println("Altura média das mulheres: " + (somaMulheres / qtdMulheres));
        } else {
            System.out.println("Nenhuma mulher registrada.");
        }

    }
}
