package selecaoPOO;
import java.util.Scanner;

public class Atividade12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o salário do colaborador: ");
        double salario = input.nextDouble();
        
        double percentual = 0;
        
        if (salario <= 280) {
            percentual = 20;
        } else if (salario > 280 && salario <= 700) {
            percentual = 15;
        } else if (salario > 700 && salario <= 1500) {
            percentual = 10;
        } else {
            percentual = 5;
        }
        
        double valorAumento = salario * (percentual / 100);
        double novoSalario = salario + valorAumento;
        
        System.out.println("Salário antes do reajuste: R$ " + salario);
        System.out.println("Percentual de aumento aplicado: " + percentual + "%");
        System.out.println("Valor do aumento: R$ " + valorAumento);
        System.out.println("Novo salário após o aumento: R$ " + novoSalario);
        
        input.close();
    }
}