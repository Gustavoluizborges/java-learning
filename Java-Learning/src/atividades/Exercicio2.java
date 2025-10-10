package atividades;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        double salarioCliente, quantidadePendencias;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu salário: ");
        salarioCliente = sc.nextDouble();
        System.out.println("Número de pendências: ");
        quantidadePendencias = sc.nextDouble();

        if (salarioCliente > 2500 && quantidadePendencias < 2){
            System.out.println("Empréstimo aprovado");
        }else{
            System.out.println("Empréstimo não aprovado");
        }
    }
}