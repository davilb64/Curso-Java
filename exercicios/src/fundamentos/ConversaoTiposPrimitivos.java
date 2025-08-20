package fundamentos;

public class ConversaoTiposPrimitivos {
	public static void main(String[] args) {
		double a = 1;//imp
		System.out.println(a);
		
		float b = (float) 1.12345678888888895461569456;//exp(CAST)
		System.out.println(b);
		
		int c = 340;
		byte d = (byte) c;
		System.out.println(d);
	}
}
