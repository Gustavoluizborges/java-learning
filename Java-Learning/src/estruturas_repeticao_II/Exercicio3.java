package estruturas_repeticao_II;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int aprovados = 0;
        double soma = 0;
        int contador = 0;

        double nota;

        System.out.println("Digite as 80 notas dos alunos (0 a 10):");

        do {
            System.out.print("Nota " + (contador + 1) + ": ");
            nota = sc.nextDouble();

            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                continue;
            }

            soma += nota;

            if (nota >= 6.0) {
                aprovados++;
            }

            contador++;

        } while (contador < 80);

        double media = soma / 80.0;

        System.out.println("\nRESULTADOS:");
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Média da turma: " + media);
    }
}
