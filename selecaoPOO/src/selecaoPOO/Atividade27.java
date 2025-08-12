package selecaoPOO;
import java.util.Scanner;

public class Atividade27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero = input.nextDouble();

        if (numero == Math.floor(numero)) {
            System.out.println("O número é inteiro.");
        } else {
            System.out.println("O número é decimal.");
        }

        input.close();
    }
}
