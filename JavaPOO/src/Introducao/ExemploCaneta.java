package Introducao;

public class ExemploCaneta 
{

	public static void main(String[] args) 
	{
		Caneta bic = new Caneta ("Roxo", 1.5);
		Caneta c1 = new Caneta ("Preta", 0.5);
		
		/*bic.carga = 70;
		c1.carga = 51;
		bic.cor = "Azul";
		c1.cor = "Preta";
		c1.ponta = 0.5;
		bic.ponta = 0.7;
		
		bic.tampar();
		*/
		
		System.out.println("Estado atual da caneta: c1");
		c1.estado();
		System.out.println("\nEstado atual da caneta: bic");
		bic.estado();
	}
}
