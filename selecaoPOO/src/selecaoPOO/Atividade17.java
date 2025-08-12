package selecaoPOO;
import java.util.Scanner;

public class Atividade17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite a primeira nota: ");
        double notaA = input.nextDouble();
        
        System.out.print("Digite a segunda nota: ");
        double notaB = input.nextDouble();
        
        double media = (notaA + notaB) / 2;
        char conceito;
        String status;
        
        if (media >= 9 && media <= 10) {
            conceito = 'A';
            status = "APROVADO";
        } else if (media >= 7.5 && media < 9) {
            conceito = 'B';
            status = "APROVADO";
        } else if (media >= 6 && media < 7.5) {
            conceito = 'C';
            status = "APROVADO";
        } else if (media >= 4 && media < 6) {
            conceito = 'D';
            status = "REPROVADO";
        } else if (media >= 0 && media < 4) {
            conceito = 'E';
            status = "REPROVADO";
        } else {
            System.out.println("Média inválida");
            input.close();
            return;
        }
        
        System.out.println("Nota 1: " + notaA);
        System.out.println("Nota 2: " + notaB);
        System.out.println("Média: " + media);
        System.out.println("Conceito: " + conceito);
        System.out.println(status);
        
        input.close();
    }
}
