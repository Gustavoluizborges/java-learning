package operadores;

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
         double gastoCliente, totalTaxa;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor total da conta: ");
        gastoCliente = sc.nextDouble();

        totalTaxa = gastoCliente * 1.10;

        System.out.printf("O valor total da conta é de: R$ %.2f ", totalTaxa);
    }
}