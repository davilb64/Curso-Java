package fundamentos;

import java.util.Scanner;

public class DesafioConversao {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Informe o primeiro salário:");
		String valor1 = entrada.next().replace(",", ".");
		
		System.out.print("Informe o segundo salário:");
		String valor2 = entrada.next().replace(",", ".");
		
		System.out.print("Informe o terceiro salário:");
		String valor3 = entrada.next().replace(",", ".");
		
		double num1 = Double.parseDouble(valor1);
		double num2 = Double.parseDouble(valor2);
		double num3 = Double.parseDouble(valor3);
		
		double media = (num1+num2+num3)/3;
		
		System.out.println("Média: " + media);
		
		
		
		entrada.close();
	}
}
