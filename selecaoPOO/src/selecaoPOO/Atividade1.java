package selecaoPOO;
import java.util.Scanner;

public class Atividade1 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Escreva um numero inteiro: ");
		int numeroA = input.nextInt();
		
		System.out.print("Escreva um numero inteiro: ");
		int numeroB = input.nextInt();
		
		if(numeroA > numeroB) {
			System.out.print("Maior numero: " + numeroA);
		} else {
			System.out.print("Maior numero: " + numeroB);
		}
		
		input.close();
	}

}
