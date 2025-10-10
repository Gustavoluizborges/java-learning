package aula4;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        int idade;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a sua idade: ");
        idade = sc.nextInt();

        if(idade < 16){
            System.out.println("Não-eleitor");
        }else if(idade >= 18 && idade <= 65){
            System.out.println("Eleitor obrigatório");
        }else if(idade >= 16 && idade < 18 || idade > 65){
            System.out.println("Eleitor facultativo");
        }
    }
}