package estrutura_decisao;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        int numero;
        Scanner sc = new Scanner (System.in);
        System.out.println("Digite um número: ");
        numero = sc.nextInt();

        if(numero >= 0 && numero <= 9){
            System.out.println("Número correto");
        }else{
            System.out.println("Número incorreto");
        }
    }
}