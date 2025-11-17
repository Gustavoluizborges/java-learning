package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        int num, i, t;
        double s;

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número inteiro e positivo: ");
        num = sc.nextInt();
        t = 1;
        s= 0;
        while(t <= num){
            s = s + (1.0 / t);
            t++;
        }
        System.out.println("Resultado da soma é " + s);
    }
}
