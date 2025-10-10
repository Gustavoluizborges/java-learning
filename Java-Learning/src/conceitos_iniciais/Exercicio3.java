package conceitos_iniciais;
import java.util.Scanner;

public class Exercicio3{
    public static void main(String[] args) {
        double ladoA, ladoB, ladoD, area1, area2, areaT;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o lado A: ");
        ladoA = sc.nextDouble();
        System.out.println("Digite o lado B: ");
        ladoB = sc.nextDouble();
        System.out.println("Digite o lado D: ");
        ladoD = sc.nextDouble();

        area1 = ladoA * ladoB;
        area2 = ladoB * ladoD;
        areaT = area1 * area2;

        System.out.println("Area 1 = " + area1);
        System.out.println("Area 2 = " + area2);
        System.out.println("Area total = " + areaT); 
    }
}