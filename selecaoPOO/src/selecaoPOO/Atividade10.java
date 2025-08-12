package selecaoPOO;
import java.util.Scanner;

public class Atividade10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número inteiro: ");
        int A = input.nextInt();
        
        System.out.print("Digite o segundo número inteiro: ");
        int B = input.nextInt();
        
        System.out.print("Digite o terceiro número inteiro: ");
        int C = input.nextInt();
        
        int maior = A;
        if (B > maior) {
            maior = B;
        }
        if (C > maior) {
            maior = C;
        }
        
        int menor = A;
        if (B < menor) {
            menor = B;
        }
        if (C < menor) {
            menor = C;
        }
        
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
        
        input.close();
    }
}
