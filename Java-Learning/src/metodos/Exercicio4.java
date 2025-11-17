package metodos;

import java.util.Scanner;

public class Exercicio4 {

    public static double getDelta(double a, double b, double c) {
        return b * b - 4 * a * c;
    }

    public static double getX1(double a, double b, double c) {
        double delta = getDelta(a, b, c);
        return (-b + Math.sqrt(delta)) / (2 * a);
    }

    public static double getX2(double a, double b, double c) {
        double delta = getDelta(a, b, c);
        return (-b - Math.sqrt(delta)) / (2 * a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o coeficiente a: ");
        double a = sc.nextDouble();

        System.out.print("Digite o coeficiente b: ");
        double b = sc.nextDouble();

        System.out.print("Digite o coeficiente c: ");
        double c = sc.nextDouble();

        double delta = getDelta(a, b, c);

        if (delta < 0) {
            System.out.println("A equação não possui raízes reais.");
        } else {
            double x1 = getX1(a, b, c);
            double x2 = getX2(a, b, c);
            System.out.println("Raiz x1: " + x1);
            System.out.println("Raiz x2: " + x2);
        }
    }
}
