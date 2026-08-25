package Polimorfismo;

public class ExemploSobrecarga {

	public static void main(String[] args) {
		ExemploSoma s = new ExemploSoma();
		s.somar();
		s.somar(4.9);
		s.somar(69);
		s.somar(3.14, 14.3);
		s.somar(6.2, 80);

	}

}
