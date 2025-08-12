package selecaoPOO;
import java.util.Scanner;

public class Atividade33 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[] gabarito = {'a','a','b','b','c','c','d','d','e','e'};
        char[] respostas = new char[10];

        System.out.print("Digite a resposta da questão 1: ");
        respostas[0] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 2: ");
        respostas[1] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 3: ");
        respostas[2] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 4: ");
        respostas[3] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 5: ");
        respostas[4] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 6: ");
        respostas[5] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 7: ");
        respostas[6] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 8: ");
        respostas[7] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 9: ");
        respostas[8] = input.next().toLowerCase().charAt(0);

        System.out.print("Digite a resposta da questão 10: ");
        respostas[9] = input.next().toLowerCase().charAt(0);

        if (respostas[0] == gabarito[0]) {
            System.out.println("Q1 : " + respostas[0] + " : Correto");
        } else {
            System.out.println("Q1 : " + respostas[0] + " : Errada, resposta correta (" + gabarito[0] + ")");
        }

        if (respostas[1] == gabarito[1]) {
            System.out.println("Q2 : " + respostas[1] + " : Correto");
        } else {
            System.out.println("Q2 : " + respostas[1] + " : Errada, resposta correta (" + gabarito[1] + ")");
        }

        if (respostas[2] == gabarito[2]) {
            System.out.println("Q3 : " + respostas[2] + " : Correto");
        } else {
            System.out.println("Q3 : " + respostas[2] + " : Errada, resposta correta (" + gabarito[2] + ")");
        }

        if (respostas[3] == gabarito[3]) {
            System.out.println("Q4 : " + respostas[3] + " : Correto");
        } else {
            System.out.println("Q4 : " + respostas[3] + " : Errada, resposta correta (" + gabarito[3] + ")");
        }

        if (respostas[4] == gabarito[4]) {
            System.out.println("Q5 : " + respostas[4] + " : Correto");
        } else {
            System.out.println("Q5 : " + respostas[4] + " : Errada, resposta correta (" + gabarito[4] + ")");
        }

        if (respostas[5] == gabarito[5]) {
            System.out.println("Q6 : " + respostas[5] + " : Correto");
        } else {
            System.out.println("Q6 : " + respostas[5] + " : Errada, resposta correta (" + gabarito[5] + ")");
        }

        if (respostas[6] == gabarito[6]) {
            System.out.println("Q7 : " + respostas[6] + " : Correto");
        } else {
            System.out.println("Q7 : " + respostas[6] + " : Errada, resposta correta (" + gabarito[6] + ")");
        }

        if (respostas[7] == gabarito[7]) {
            System.out.println("Q8 : " + respostas[7] + " : Correto");
        } else {
            System.out.println("Q8 : " + respostas[7] + " : Errada, resposta correta (" + gabarito[7] + ")");
        }

        if (respostas[8] == gabarito[8]) {
            System.out.println("Q9 : " + respostas[8] + " : Correto");
        } else {
            System.out.println("Q9 : " + respostas[8] + " : Errada, resposta correta (" + gabarito[8] + ")");
        }

        if (respostas[9] == gabarito[9]) {
            System.out.println("Q10 : " + respostas[9] + " : Correto");
        } else {
            System.out.println("Q10 : " + respostas[9] + " : Errada, resposta correta (" + gabarito[9] + ")");
        }

        input.close();
    }
}
