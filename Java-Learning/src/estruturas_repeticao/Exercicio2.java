package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        while(i < 100){
            if(i <= 51){
                i++;
                System.out.println(i);
            }else{
                i += 2;
                System.out.println(i);
            }
        }
    }
}