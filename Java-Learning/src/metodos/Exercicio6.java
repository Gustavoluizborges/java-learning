package metodos;

import java.util.Scanner;

public class Exercicio6 {
    public static double aplicarDesconto(double valor) {
        return valor * 0.91; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do produto: ");
        double valor = sc.nextDouble();

        double valorComDesconto = aplicarDesconto(valor);
        System.out.println("Valor com desconto: R$ " + valorComDesconto);
    }
}