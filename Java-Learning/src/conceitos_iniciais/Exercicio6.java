package conceitos_iniciais;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        int numero1, numero2, soma, subtracao, multiplicacao;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        numero1 = sc.nextInt();
        System.out.println("Digite o segundo número: ");
        numero2 = sc.nextInt();

        soma = numero1 + numero2;
        subtracao = numero1 - numero2;
        multiplicacao = numero1 * numero2;

        System.out.println("Soma =  " + soma); 
        System.out.println("Subtração = " + subtracao); 
        System.out.println("Multipliacação = " + multiplicacao); 
    }
}
