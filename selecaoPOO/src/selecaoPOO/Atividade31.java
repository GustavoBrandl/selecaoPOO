package selecaoPOO;
import java.util.Scanner;

public class Atividade31 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Quantidade de morangos (Kg): ");
        double morangoKg = input.nextDouble();

        System.out.print("Quantidade de maçãs (Kg): ");
        double macaKg = input.nextDouble();

        double precoMorango = (morangoKg <= 5) ? 2.50 : 2.20;
        double precoMaca = (macaKg <= 5) ? 1.80 : 1.50;

        double totalMorango = morangoKg * precoMorango;
        double totalMaca = macaKg * precoMaca;

        double totalCompra = totalMorango + totalMaca;
        double totalKg = morangoKg + macaKg;

        if (totalKg > 8 || totalCompra > 25) {
            totalCompra = totalCompra * 0.9;
        }

        System.out.printf("Valor a pagar: R$ %.2f%n", totalCompra);

        input.close();
    }
}
