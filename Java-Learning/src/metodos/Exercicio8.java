package metodos;

import java.util.Scanner;

public class Exercicio8 {
    public static double valorCofre(int vinteCinco, int dez, int cinco) {
        double total = vinteCinco * 0.25 + dez * 0.10 + cinco * 0.05;
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantidade de moedas de 25 centavos: ");
        int moedas25 = sc.nextInt();

        System.out.print("Quantidade de moedas de 10 centavos: ");
        int moedas10 = sc.nextInt();

        System.out.print("Quantidade de moedas de 5 centavos: ");
        int moedas5 = sc.nextInt();

        double totalReais = valorCofre(moedas25, moedas10, moedas5);
        System.out.println("Valor total em reais: R$ " + totalReais);
    }
}
