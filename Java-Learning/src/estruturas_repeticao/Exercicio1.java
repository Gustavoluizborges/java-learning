package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;

        while(i < 101){
            if(i % 2 == 0){
                System.out.println( i + " Número par");
            }
            i++;
        }
    }
}