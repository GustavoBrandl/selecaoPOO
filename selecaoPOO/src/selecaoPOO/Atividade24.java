package selecaoPOO;
import java.util.Scanner;

public class Atividade24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite a nota A: ");
        double notaA = input.nextDouble();
        
        System.out.print("Digite a nota B: ");
        double notaB = input.nextDouble();
        
        System.out.print("Digite a nota C: ");
        double notaC = input.nextDouble();
        
        double media = (notaA + notaB + notaC) / 3;
        
        if (media == 10) {
            System.out.println("Aprovado com Distinção. Média: " + media);
        } else if (media >= 7) {
            System.out.println("Aprovado. Média: " + media);
        } else {
            System.out.println("Reprovado. Média: " + media);
        }
        
        input.close();
    }
}
