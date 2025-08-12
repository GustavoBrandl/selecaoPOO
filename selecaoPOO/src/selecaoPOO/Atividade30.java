package selecaoPOO;
import java.util.Scanner;

public class Atividade30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a quantidade de litros: ");
        double litros = input.nextDouble();

        System.out.print("Digite o tipo de combustível (A-álcool, G-gasolina): ");
        char tipoCombustivel = input.next().toUpperCase().charAt(0);

        double precoLitro = 0;
        double descontoPorLitro = 0;
        double valorTotal = 0;

        if (tipoCombustivel == 'A') {
            precoLitro = 1.90;
            if (litros <= 20) {
                descontoPorLitro = 0.03;
            } else {
                descontoPorLitro = 0.05;
            }
        } else if (tipoCombustivel == 'G') {
            precoLitro = 2.50;
            if (litros <= 20) {
                descontoPorLitro = 0.04;
            } else {
                descontoPorLitro = 0.06;
            }
        } else {
            System.out.println("Tipo de combustível inválido.");
            input.close();
            return;
        }

        valorTotal = litros * precoLitro * (1 - descontoPorLitro);

        System.out.printf("Valor a pagar: R$ %.2f%n", valorTotal);

        input.close();
    }
}
