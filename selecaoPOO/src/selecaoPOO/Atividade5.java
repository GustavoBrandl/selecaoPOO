package selecaoPOO;
import java.util.Scanner;

public class Atividade5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite uma letra: ");
        String letra = input.nextLine().trim().toUpperCase();
        
        if (letra.equals("A") || letra.equals("E") || letra.equals("I") || letra.equals("O") || letra.equals("U")) {
            System.out.print("É vogal");
        } else {
            System.out.print("É consoante");
        }
        
        input.close();
    }
}