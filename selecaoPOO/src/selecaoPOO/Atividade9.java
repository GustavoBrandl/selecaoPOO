package selecaoPOO;
import java.util.Scanner;

public class Atividade9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite a altura (em metros): ");
        double altura = input.nextDouble();
        
        System.out.print("Digite o peso (em kg): ");
        double peso = input.nextDouble();
        
        System.out.print("Digite o sexo (M para masculino, F para feminino): ");
        char sexo = input.next().toUpperCase().charAt(0);
        
        double pesoIdeal = 0;
        
        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido.");
            input.close();
            return;
        }
        
        System.out.println("Altura: " + altura);
        System.out.println("Peso: " + peso);
        System.out.println("Sexo: " + sexo);
        System.out.println("Peso Ideal: " + pesoIdeal);
        
        if (peso > pesoIdeal) {
            System.out.println("Está acima do peso ideal.");
        } else if (peso < pesoIdeal) {
            System.out.println("Está abaixo do peso ideal.");
        } else {
            System.out.println("Está no peso ideal.");
        }
        
        input.close();
    }
}
