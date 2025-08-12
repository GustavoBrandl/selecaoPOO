package selecaoPOO;
import java.util.Scanner;

public class Atividade15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o preço de custo do produto: ");
        double preco = input.nextDouble();
        
        System.out.print("Digite o código de origem: ");
        int codigo = input.nextInt();
        
        String procedencia;
        
        if (codigo == 1) {
            procedencia = "Sul";
        } else if (codigo == 2) {
            procedencia = "Norte";
        } else if (codigo == 3) {
            procedencia = "Leste";
        } else if (codigo == 4) {
            procedencia = "Oeste";
        } else if (codigo == 5 || codigo == 6) {
            procedencia = "Nordeste";
        } else if (codigo == 7 || codigo == 8) {
            procedencia = "Centro-oeste";
        } else {
            procedencia = "Importado";
        }
        
        System.out.println("Preço: R$ " + preco);
        System.out.println("Procedência: " + procedencia);
        
        input.close();
    }
}