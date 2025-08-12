package selecaoPOO;
import java.util.Scanner;

public class Atividade20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite um ano: ");
        int ano = input.nextInt();
        
        boolean bissexto = false;
        
        if ((ano % 400) == 0) {
            bissexto = true;
        } else if ((ano % 4) == 0 && (ano % 100) != 0) {
            bissexto = true;
        }
        
        if (bissexto) {
            System.out.println(ano + " é ano bissexto.");
        } else {
            System.out.println(ano + " não é ano bissexto.");
        }
        
        input.close();
    }
}
