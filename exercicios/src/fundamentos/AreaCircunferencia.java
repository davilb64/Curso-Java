package fundamentos;

public class AreaCircunferencia {
	
	public static void main(String[] args) {
		double raio = 3.4, saida;
		final double PI = 3.14159;
		saida = PI * raio * raio;
		
		System.out.println(saida);
		
		raio = 10;
		saida = PI * raio * raio;
		
		System.out.println("Área = " + saida + " m2\n");
	}
}
