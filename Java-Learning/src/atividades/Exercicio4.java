package atividades;

import java.util.Scanner;

public class Exercicio4 {
        public static void main(String[] args) {
            int menu;
            Scanner sc = new Scanner(System.in);
            System.out.println("1 - Hambúrguer (R$ 10,00)\n2 - Cachorro quente (R$ 7,00)\n3 - Polenta Frita (R$ 5,00) ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("Opção selecionada: Hambúrguer\nValor: R$ 10,00");
                    break;
                case 2:
                    System.out.println("Opção selecionada: Cachorro quente\nValor: R$ 7,00");
                    break;
                case 3:
                    System.out.println("Opção selecionada: Polenta Frita\nValor: R$ 5,00");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            };
        }
}