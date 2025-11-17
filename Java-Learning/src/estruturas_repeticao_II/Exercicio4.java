package estruturas_repeticao_II;

import java.util.Scanner;

public class Exercicio4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int qtdPessoas = 0;
        int qtdHomens = 0;
        int mulheresSalarioBaixo = 0;

        double somaIdades = 0;
        double somaSalariosHomens = 0;

        int idade;
        String sexo;
        double salario;

        do {
            System.out.print("Idade: ");
            idade = sc.nextInt();

            if (idade < 0) {
                break;
            }

            System.out.print("Sexo (M/F): ");
            sexo = sc.next().toUpperCase();

            System.out.print("Salário: ");
            salario = sc.nextDouble();

            somaIdades += idade;
            qtdPessoas++;

            if (sexo.equals("M")) {
                somaSalariosHomens += salario;
                qtdHomens++;
            }

            if (sexo.equals("F") && salario < 600) {
                mulheresSalarioBaixo++;
            }

            System.out.println();

        } while (true);

        if (qtdPessoas == 0) {
            System.out.println("\nNenhum dado válido foi inserido.");
        } else {
            double mediaIdades = somaIdades / qtdPessoas;

            System.out.println("\nRESULTADOS:");
            System.out.println("a) Média de idade do grupo: " + mediaIdades);

            if (qtdHomens > 0) {
                double mediaSalariosHomens = somaSalariosHomens / qtdHomens;
                System.out.println("b) Média dos salários dos homens: " + mediaSalariosHomens);
            } else {
                System.out.println("b) Nenhum homem informado.");
            }

            System.out.println("c) Mulheres com salário < R$600,00: " + mulheresSalarioBaixo);
        }
    }
}