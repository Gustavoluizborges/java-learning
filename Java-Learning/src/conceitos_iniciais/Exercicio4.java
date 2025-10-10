package conceitos_iniciais;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        double valorCotacao, valorDigitado, conversao;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor a ser convertido: $ ");
        valorDigitado = sc.nextDouble();
        valorCotacao = 5.43;

        conversao = valorDigitado * valorCotacao;

        System.out.printf("O valor convertido é: R$ %.2f", conversao);
    }
}