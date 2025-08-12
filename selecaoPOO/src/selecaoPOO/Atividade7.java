package selecaoPOO;
import java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número inteiro: ");
        int numeroA = input.nextInt();
        
        System.out.print("Digite o segundo número inteiro: ");
        int numeroB = input.nextInt();
        
        System.out.print("Digite o terceiro número inteiro: ");
        int numeroC = input.nextInt();
        
        int maior, meio, menor;
        
        if (numeroA >= numeroB && numeroA >= numeroC) {
            maior = numeroA;
            if (numeroB >= numeroC) {
                meio = numeroB;
                menor = numeroC;
            } else {
                meio = numeroC;
                menor = numeroB;
            }
        } else if (numeroB >= numeroA && numeroB >= numeroC) {
            maior = numeroB;
            if (numeroA >= numeroC) {
                meio = numeroA;
                menor = numeroC;
            } else {
                meio = numeroC;
                menor = numeroA;
            }
        } else {
            maior = numeroC;
            if (numeroA >= numeroB) {
                meio = numeroA;
                menor = numeroB;
            } else {
                meio = numeroB;
                menor = numeroA;
            }
        }
        
        System.out.println("Números em ordem decrescente: " + maior + ", " + meio + ", " + menor);
        
        input.close();
    }
}
