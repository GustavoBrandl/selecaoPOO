package selecaoPOO;
import java.util.Scanner;

public class Atividade16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite a primeira nota: ");
        double notaA = input.nextDouble();
        
        System.out.print("Digite a segunda nota: ");
        double notaB = input.nextDouble();
        
        double media = (notaA + notaB) / 2;
        
        if (media >= 0 && media < 3) {
            System.out.println("Reprovado");
        } else if (media >= 3 && media < 7) {
            System.out.println("Em Exame");
        } else if (media >= 7 && media <= 10) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Média inválida");
        }
        
        input.close();
    }
}
