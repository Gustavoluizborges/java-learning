package atividades;
import java.util.Scanner;


public class Exercicio1 {
    public static void main(String[] args) {
        int dependentes;
        String nome, cargo;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        nome = sc.next();
        System.out.println("Digite a quantidade de dependentes: ");
        dependentes = sc.nextInt();
        System.out.println("Digite seu cargo: ");
        cargo = sc.next();

        System.out.println("Nome do funcionário: " + nome);
        System.out.println("Dependentes: " + dependentes);
        System.out.println("Cargo: " + cargo); 
    }
}
