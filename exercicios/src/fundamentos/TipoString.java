package fundamentos;

public class TipoString {
	public static void main(String[] args) {
		System.out.println("Olá!".charAt(1));
		
		String s = "Boa tarde";
		System.out.println(s.concat("!!!"));
		///usamos muitos métodos em java
		
		System.out.printf("Saudação: %s\n", s);///igual em C
		
		String frase = String.format("Saudação: %s", s);
		System.out.println(frase);
	}
}
