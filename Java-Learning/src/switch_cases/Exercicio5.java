package switch_cases;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        int retorno, menu;
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual será o seu destino? ");
        System.out.println("[1] Região Norte\\n [2] Região Nordeste\\n [3] Região Centro-Oeste\\n [4] Região Sul\n");
        menu = sc.nextInt();
        System.out.println("A viagem incluí retorno? [1] Sim [2] Não\n");
        retorno = sc.nextInt();

        switch (menu){
            case 1:
                if(retorno == 1){
                    System.out.println("O valor da sua passagem é de R$ 900,00");
                }else{
                    System.out.println("O valor da sua passagem é de R$ 500,00");
                }
                break;
            case 2:
                if(retorno == 1){
                    System.out.println("O valor da sua passagem é de R$ 650,00");
                }else{
                    System.out.println("O valor da sua passagem é de R$ 350,00");
                }
                break;
            case 3:
                if(retorno == 1){
                    System.out.println("O valor da sua passagem é de R$ 600,00");
                }else{
                    System.out.println("O valor da sua passagem é de R$ 350,00");
                }
                break;
            case 4:
                if(retorno == 1){
                    System.out.println("O valor da sua passagem é de R$ 550,00");
                }else{
                    System.out.println("O valor da sua passagem é de R$ 600,00");
                }
                break;
            default:
                System.out.println("Opção inválida...");
        }
    }
}