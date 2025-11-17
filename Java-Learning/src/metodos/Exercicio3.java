package metodos;

import java.util.Scanner;

public class Exercicio3 {
    public static double calcularParcela(double valorCompra, int parcelas) {
        double valorComJuros = valorCompra * 1.05;
        return valorComJuros / parcelas;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = sc.nextDouble();

        System.out.print("Digite a quantidade de parcelas: ");
        int parcelas = sc.nextInt();

        double valorParcela = calcularParcela(valorCompra, parcelas);
        System.out.println("Valor de cada parcela: R$ " + valorParcela);
    }
}