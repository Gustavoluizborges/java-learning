package switch_cases;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        String operador;
        double numero1, numero2, resultado;
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual é a operação desejada? ");
        System.out.println(" [ + ]\n [ - ] \n [ * ] \n [ / ]\n");
        operador = sc.next();
        System.out.println("Digite o primeiro número: ");
        numero1 = sc.nextDouble();
        System.out.println("Digite o segundo número: ");
        numero2 = sc.nextDouble();


        switch(operador){
            case "+":
                resultado = numero1 + numero2;
                System.out.println("O resultado da soma é:  " + resultado);
                break;
            case "-":
                resultado = numero1 - numero2;
                System.out.println("O resultado da subtração é:  " + resultado);
                break;
            case "*":
                resultado = numero1 * numero2;
                System.out.println("O resultado da multiplicação é:  " + resultado);
                break;
            case "/":
                resultado = numero1 / numero2;
                System.out.println("O resultado da divisão é:  " + resultado);
                break;
            default:
                System.out.println("Operação inválida...");
        }
    }
}