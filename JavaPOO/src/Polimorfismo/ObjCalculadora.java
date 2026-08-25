package Polimorfismo;

public class ObjCalculadora {

	public static void main(String[] args) {
		Calculadora top = new Calculadora();
		
		top.somar(12.6, 45.7);
		top.dividir(76.2, 24.9);
		top.multiplicar(3.33, 34.9);
		top.dividir(56.4, 1);
		top.getN1();
		top.getN2();
	}
}
