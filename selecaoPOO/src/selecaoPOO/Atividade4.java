package selecaoPOO;
import java.util.Scanner;

public class Atividade4 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Digite um ano de quatro digitos (yyyy): ");
		int ano = input.nextInt();
		
		if(ano % 100 == 0) {
			if(ano % 400 == 0) {
				System.out.print("É um ano bissexto");
			} else {
				System.out.print("Não é um ano bissexto");
			}
		} else {
			if(ano % 4 == 0) {
				System.out.print("É um ano bissexto");
			} else {
				System.out.print("Não é um ano bissexto");
			}
		}
		
		input.close();
	}

}
