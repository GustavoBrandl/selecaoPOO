package selecaoPOO;
import java.util.Scanner;

public class Atividade28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o númeroA: ");
        double numeroA = input.nextDouble();

        System.out.print("Digite o númeroB: ");
        double numeroB = input.nextDouble();

        System.out.println("Escolha a operação: +, -, *, /");
        String operacao = input.next();

        double resultado = 0;
        boolean operacaoValida = true;

        switch (operacao) {
            case "+":
                resultado = numeroA + numeroB;
                break;
            case "-":
                resultado = numeroA - numeroB;
                break;
            case "*":
                resultado = numeroA * numeroB;
                break;
            case "/":
                if (numeroB != 0) {
                    resultado = numeroA / numeroB;
                } else {
                    System.out.println("Divisão por zero não é permitida.");
                    operacaoValida = false;
                }
                break;
            default:
                System.out.println("Operação inválida.");
                operacaoValida = false;
        }

        if (operacaoValida) {
            System.out.printf("Resultado: %.2f%n", resultado);

            int parteInteira = (int) resultado;
            if (parteInteira % 2 == 0) {
                System.out.println("O resultado é par.");
            } else {
                System.out.println("O resultado é ímpar.");
            }

            if (resultado > 0) {
                System.out.println("O resultado é positivo.");
            } else if (resultado < 0) {
                System.out.println("O resultado é negativo.");
            } else {
                System.out.println("O resultado é zero.");
            }

            if (resultado == Math.floor(resultado)) {
                System.out.println("O resultado é inteiro.");
            } else {
                System.out.println("O resultado é decimal.");
            }
        }

        input.close();
    }
}
