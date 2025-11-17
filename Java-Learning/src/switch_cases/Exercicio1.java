package switch_cases;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        int menu;
        double salario, salarioFinal;
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual o seu cargo");
        System.out.println(" [1] Escrituário\n [2] Secretário\n [3] Caixa\n [4] Gerente\n [5] Diretor\n");
        menu = sc.nextInt();
        System.out.println("Digite seu salário: ");
        salario = sc.nextDouble();

        switch(menu){
            case 1:
                salarioFinal = salario * 0.5 + salario;
                System.out.println("O seu salário atual com aumento é: R$ " + salarioFinal);
                break;
            case 2:
                salarioFinal = salario * 0.35 + salario;
                System.out.println("O seu salário atual com aumento é: R$ " + salarioFinal);
                break;
            case 3:
                salarioFinal = salario * 0.2 + salario;
                System.out.println("O seu salário atual com aumento é: R$ " + salarioFinal);
                break;
            case 4:
                salarioFinal = salario * 0.1 + salario;
                System.out.println("O seu salário atual com aumento é: R$ " + salarioFinal);
                break;
            case 5:
                System.out.println("O seu salário não receberá aumentos!");
                break;
            default:
                System.out.println("Opção inválida...");
        }
    }
}