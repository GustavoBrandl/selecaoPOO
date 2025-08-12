package selecaoPOO;
import java.util.Scanner;

public class Atividade21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite uma data (dd/mm/aaaa): ");
        String data = input.nextLine();
        
        String[] partes = data.split("/");
        
        if (partes.length != 3) {
            System.out.println("Data inválida");
            input.close();
            return;
        }
        
        int dia, mes, ano;
        
        try {
            dia = Integer.parseInt(partes[0]);
            mes = Integer.parseInt(partes[1]);
            ano = Integer.parseInt(partes[2]);
        } catch (NumberFormatException e) {
            System.out.println("Data inválida");
            input.close();
            return;
        }
        
        boolean dataValida = true;
        
        if (ano < 1) {
            dataValida = false;
        } else if (mes < 1 || mes > 12) {
            dataValida = false;
        } else {
            int[] diasPorMes = {31, ( (ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0) ) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            if (dia < 1 || dia > diasPorMes[mes - 1]) {
                dataValida = false;
            }
        }
        
        if (dataValida) {
            System.out.println("Data válida");
        } else {
            System.out.println("Data inválida");
        }
        
        input.close();
    }
}
