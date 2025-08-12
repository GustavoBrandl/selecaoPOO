package selecaoPOO;
import java.util.Scanner;

public class Atividade18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o lado A do triângulo: ");
        double A = input.nextDouble();
        
        System.out.print("Digite o lado B do triângulo: ");
        double B = input.nextDouble();
        
        System.out.print("Digite o lado C do triângulo: ");
        double C = input.nextDouble();
        
        if (A + B > C && A + C > B && B + C > A) {
            if (A == B && B == C) {
                System.out.println("Triângulo Equilátero");
            } else if (A == B || A == C || B == C) {
                System.out.println("Triângulo Isósceles");
            } else {
                System.out.println("Triângulo Escaleno");
            }
        } else {
            System.out.println("Não formam um triângulo");
        }
        
        input.close();
    }
}
