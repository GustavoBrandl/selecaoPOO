package selecaoPOO;
import java.util.Scanner;

public class Atividade11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o turno que você estuda (M - Matutino, V - Vespertino, N - Noturno): ");
        char turno = input.next().toUpperCase().charAt(0);
        
        if (turno == 'M') {
            System.out.println("Bom Dia!");
        } else if (turno == 'V') {
            System.out.println("Boa Tarde!");
        } else if (turno == 'N') {
            System.out.println("Boa Noite!");
        } else {
            System.out.println("Turno inválido.");
        }
        
        input.close();
    }
}