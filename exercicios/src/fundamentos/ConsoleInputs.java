package fundamentos;

import java.util.Scanner;

public class ConsoleInputs {
	public static void main(String[] args) {
		System.out.print("Bom");
		System.out.println(" dia!");
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Nome: ");
		String nome = entrada.nextLine();
		System.out.println("Nome: "+nome);
		
		entrada.close();
	}
}

