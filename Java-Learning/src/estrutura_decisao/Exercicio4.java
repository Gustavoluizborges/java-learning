package aula4;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        double delta, x1, x2, a, b;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de delta: ");
        delta  = sc.nextDouble();
        System.out.println("Digite o valor de A: ");
        a = sc.nextDouble();
        System.out.println("Digite o valor de B: ");
        b  = sc.nextDouble();

        if(delta <= 0){
            System.out.println("Não serão calculadas as raízes");
        }else{
            x1 = ((-b + Math.sqrt(delta)) / 2 * a);
            x2 = ((-b - Math.sqrt(delta)) / 2 * a);
            System.out.println("O valor de x1 é: " + x1 + " e o valor de x2 é: " + x2);
        }
    }
}
