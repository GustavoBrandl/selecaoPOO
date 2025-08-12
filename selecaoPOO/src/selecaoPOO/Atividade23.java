package selecaoPOO;
import java.util.Scanner;

public class Atividade23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite a idade do aluno A: ");
        int idadeA = input.nextInt();
        
        System.out.print("Digite a idade do aluno B: ");
        int idadeB = input.nextInt();
        
        System.out.print("Digite a idade do aluno C: ");
        int idadeC = input.nextInt();
        
        double media = (idadeA + idadeB + idadeC) / 3.0;
        
        if (media < 25) {
            System.out.println("Turma Jovem");
        } else if (media >= 25 && media <= 40) {
            System.out.println("Turma Adulta");
        } else {
            System.out.println("Turma Idosa");
        }
        
        input.close();
    }
}
