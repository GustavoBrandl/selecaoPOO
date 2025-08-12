package selecaoPOO;
import java.util.Scanner;

public class Atividade3 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("F ou M? ");
		String genero = input.nextLine().trim();
		
		if (genero.equalsIgnoreCase("F")) {
		    System.out.print("Feminino");
		} else if (genero.equalsIgnoreCase("M")) {
		    System.out.print("Masculino");
		} else {
		    System.out.print("Dado invalido");
		}
		input.close();
	}

}
