package switch_cases;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        int mes;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número entre 1 e 12: ");
        mes = sc.nextInt();

        switch (mes){
            case 1:
                System.out.println("O mês 1 é Janeiro");
                break;
            case 2:
                System.out.println("O mês 2 é Fevereiro");
                break;
            case 3:
                System.out.println("O mês 3 é Março");
                break;
            case 4:
                System.out.println("O mês 4 é Abril");
                break;
            case 5:
                System.out.println("O mês 5 é Maio");
                break;
            case 6:
                System.out.println("O mês 6 é Junho");
                break;
            case 7:
                System.out.println("O mês 7 é Julho");
                break;
            case 8:
                System.out.println("O mês 8 é Agosto");
                break;
            case 9:
                System.out.println("O mês 9 é Setembro");
                break;
            case 10:
                System.out.println("O mês 10 é Outubro");
                break;
            case 11:
                System.out.println("O mês 11 é Novembro");
                break;
            case 12:
                System.out.println("O mês 12 é Dezembro");
                break;
            default:
                System.out.println("Não existe mês com o número" + mes);
        }
    }
}
