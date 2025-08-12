package selecaoPOO;
import java.util.Scanner;

public class Atividade8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite a primeira nota: ");
        double notaA = input.nextDouble();
        
        System.out.print("Digite a segunda nota: ");
        double notaB = input.nextDouble();
        
        double media = (notaA + notaB) / 2;
        
        if (media >= 6) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
        
        input.close();
    }
}
