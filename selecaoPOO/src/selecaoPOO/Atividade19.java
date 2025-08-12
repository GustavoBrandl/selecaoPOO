package selecaoPOO;
import java.util.Scanner;

public class Atividade19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o valor de A: ");
        double A = input.nextDouble();
        
        if (A == 0) {
            System.out.println("Não é uma equação do segundo grau.");
            input.close();
            return;
        }
        
        System.out.print("Digite o valor de B: ");
        double B = input.nextDouble();
        
        System.out.print("Digite o valor de C: ");
        double C = input.nextDouble();
        
        double delta = B * B - 4 * A * C;
        
        if (delta < 0) {
            System.out.println("A equação não possui raízes reais.");
        } else if (delta == 0) {
            double raiz = -B / (2 * A);
            System.out.println("A equação possui uma raiz real: " + raiz);
        } else {
            double raiz1 = (-B + Math.sqrt(delta)) / (2 * A);
            double raiz2 = (-B - Math.sqrt(delta)) / (2 * A);
            System.out.println("A equação possui duas raízes reais:");
            System.out.println("Raiz 1: " + raiz1);
            System.out.println("Raiz 2: " + raiz2);
        }
        
        input.close();
    }
}
