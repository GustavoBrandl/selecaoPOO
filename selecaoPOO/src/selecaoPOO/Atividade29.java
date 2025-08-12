package selecaoPOO;
import java.util.Scanner;

public class Atividade29 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int respostasSim = 0;

        System.out.print("Telefonou para a vítima? (s/n): ");
        char respostaA = input.next().toLowerCase().charAt(0);
        if (respostaA == 's') respostasSim++;

        System.out.print("Esteve no local do crime? (s/n): ");
        char respostaB = input.next().toLowerCase().charAt(0);
        if (respostaB == 's') respostasSim++;

        System.out.print("Mora perto da vítima? (s/n): ");
        char respostaC = input.next().toLowerCase().charAt(0);
        if (respostaC == 's') respostasSim++;

        System.out.print("Devia para a vítima? (s/n): ");
        char respostaD = input.next().toLowerCase().charAt(0);
        if (respostaD == 's') respostasSim++;

        System.out.print("Já trabalhou com a vítima? (s/n): ");
        char respostaE = input.next().toLowerCase().charAt(0);
        if (respostaE == 's') respostasSim++;

        if (respostasSim == 2) {
            System.out.println("Classificação: Suspeita");
        } else if (respostasSim >= 3 && respostasSim <= 4) {
            System.out.println("Classificação: Cúmplice");
        } else if (respostasSim == 5) {
            System.out.println("Classificação: Assassino");
        } else {
            System.out.println("Classificação: Inocente");
        }

        input.close();
    }
}
