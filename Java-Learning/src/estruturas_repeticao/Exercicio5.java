package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int valor, positivos, negativos, menor;
        String menu;
        positivos = 0;
        negativos = 0;

        while (true){
            System.out.println("Digite um valor: \nDigite [S] para SAIR" );
            valor = sc.nextInt();
            menu = sc.next().toLowerCase();
                if(valor > 0){
                    positivos++;
                }else if(valor < 0){
                    negativos++;
                }else if(menu.equals("s")){
                    break;
                }else{
                    System.out.println("Dígito inválido!");
                }
        }
        System.out.println("Total de negativos: " + negativos + "\n Total de positivos: " + positivos);
    }
}
