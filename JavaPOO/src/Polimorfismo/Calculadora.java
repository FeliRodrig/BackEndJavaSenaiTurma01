package Polimorfismo;

public class Calculadora {
	
	private double n1 = 0;
	private double n2 = 0;
	
	//Soma
	
	public void somar(double x, double y)
	{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A soma é: " + (n1+n2));
	}
	
	public void somar(double x, double y, double z)
	{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A soma é: " + (n1+n2));
	}
	
	public void somar(double y, float x, double z)
	{
		this.n2 = y;
		this.n1 = z;
		System.out.println("A soma é: " + (n1+n2));
	}
	
	//Subtração
	
	public void subtrair(double x, double y)
	{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A subtração é: " + (n1-n2));
	}
	
	public void subtrair(double x, double y, double z)
	{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A subtração é: " + (n1-n2));
	}
	
	public void subtrair(double y, float x, double z)
	{
		this.n2 = y;
		this.n1 = z;
		System.out.println("A subtração é: " + (n1-n2));
	}
	
	//Multiplicação
	
	public void multiplicar(double x, double y)
	{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A multiplicação é: " + (n1*n2));
	}
	
	public void multiplicar(double x, double y, double z)
	{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A multiplicação é: " + (n1*n2));
	}
	
	public void multiplicar(double y, float x, double z)
	{
		this.n2 = y;
		this.n1 = z;
		System.out.println("A multiplicação é: " + (n1*n2));
	}
	
	// Divisão
	
	public void dividir(double x, double y)
	{
		if(x == 0 || y == 0)
		{
			System.out.print("A divisão é: ");
			System.out.println("ERROR!! DIVISÃO POR 0");
		}
		else
		{
			this.n1 = x;
			this.n2 = y;
			System.out.println("A divisão é: " + (n1/n2));
		}
	}
	
	public void dividir(double x, double y, double z)
	{
		if(x == 0 || y == 0)
		{
			System.out.print("A divisão é: ");
			System.out.println("ERROR!! DIVISÃO POR 0");
		}
		else
		{
		this.n1 = x;
		this.n2 = y;
		System.out.println("A divisão é: " + (n1/n2));
		}
	}
	
	public void dividir(double y, float x, double z)
	{
		if(x == 0 || y == 0)
		{
			System.out.print("A divisão é: ");
			System.out.println("ERROR!! DIVISÃO POR 0");
		}
		else
		{
		this.n2 = y;
		this.n1 = z;
		System.out.println("A divisão é: " + (n1/n2));
		}
	}

	public double getN1() {
		return n1;
	}

	public double getN2() {
		return n2;
	}

}
