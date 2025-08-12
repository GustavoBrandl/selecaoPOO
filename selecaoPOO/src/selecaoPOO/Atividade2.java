package selecaoPOO;
import java.util.Scanner;

public class Atividade2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Escreva um numero inteiro: ");
		int numero = input.nextInt();
		
		if (numero > 0) {
			System.out.print("É um numero positivo");
		} else if (numero < 0) {
			System.out.print("É um numero negativo");
		} else {
			System.out.print("É um numero nulo");
		}
		
		input.close();
	}

}
