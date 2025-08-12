package selecaoPOO;
import java.util.Scanner;

public class Atividade32 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o tipo de carne (F - Filé Duplo, A - Alcatra, P - Picanha): ");
        char tipoCarne = input.next().toUpperCase().charAt(0);

        System.out.print("Digite a quantidade de carne (Kg): ");
        double quantidadeKg = input.nextDouble();

        System.out.print("Pagamento com cartão Tabajara? (s/n): ");
        char cartaoTabajara = input.next().toLowerCase().charAt(0);

        double precoKg = 0;

        if (tipoCarne == 'F') {
            if (quantidadeKg <= 5) {
                precoKg = 4.90;
            } else {
                precoKg = 5.80;
            }
        } else if (tipoCarne == 'A') {
            if (quantidadeKg <= 5) {
                precoKg = 5.90;
            } else {
                precoKg = 6.80;
            }
        } else if (tipoCarne == 'P') {
            if (quantidadeKg <= 5) {
                precoKg = 6.90;
            } else {
                precoKg = 7.80;
            }
        } else {
            System.out.println("Tipo de carne inválido.");
            input.close();
            return;
        }

        double valorTotal = quantidadeKg * precoKg;
        double desconto = 0;

        if (cartaoTabajara == 's') {
            desconto = valorTotal * 0.05;
        }

        double valorAPagar = valorTotal - desconto;

        String nomeCarne = "";
        if (tipoCarne == 'F') nomeCarne = "Filé Duplo";
        else if (tipoCarne == 'A') nomeCarne = "Alcatra";
        else if (tipoCarne == 'P') nomeCarne = "Picanha";

        System.out.println("----- CUPOM FISCAL -----");
        System.out.printf("Tipo de carne: %s%n", nomeCarne);
        System.out.printf("Quantidade: %.2f Kg%n", quantidadeKg);
        System.out.printf("Preço total: R$ %.2f%n", valorTotal);
        System.out.printf("Tipo de pagamento: %s%n", (cartaoTabajara == 's') ? "Cartão Tabajara" : "Outro");
        System.out.printf("Valor do desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor a pagar: R$ %.2f%n", valorAPagar);

        input.close();
    }
}
