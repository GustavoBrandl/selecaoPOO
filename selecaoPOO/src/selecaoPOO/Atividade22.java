package selecaoPOO;
import java.util.Scanner;

public class Atividade22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro menor que 1000: ");
        int numero = input.nextInt();
        
        if (numero < 0 || numero >= 1000) {
            System.out.println("Número inválido");
            input.close();
            return;
        }
        
        int centenas = numero / 100;
        int dezenas = (numero % 100) / 10;
        int unidades = numero % 10;
        
        StringBuilder resultado = new StringBuilder();
        
        if (centenas > 0) {
            resultado.append(centenas);
            resultado.append(centenas == 1 ? " centena" : " centenas");
        }
        
        if (dezenas > 0) {
            if (resultado.length() > 0) resultado.append(", ");
            resultado.append(dezenas);
            resultado.append(dezenas == 1 ? " dezena" : " dezenas");
        }
        
        if (unidades > 0) {
            if (resultado.length() > 0) resultado.append(" e ");
            resultado.append(unidades);
            resultado.append(unidades == 1 ? " unidade" : " unidades");
        }
        
        if (resultado.length() == 0) {
            resultado.append("0 unidades");
        }
        
        System.out.println(numero + " = " + resultado.toString());
        
        input.close();
    }
}
