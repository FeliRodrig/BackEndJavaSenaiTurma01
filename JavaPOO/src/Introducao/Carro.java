package Introducao;

public class Carro {
	/* 
	 Crie uma classe CARRO com os ATRIBUTOS:
	 marca
	 modelo
	 cor
	 ano
	 e os METODOS:
	 ligar
	 desligar
	 acelerar
	 freiar
	 */
	
	String marca;
	String modelo;
	String cor;
	int ano;
	int velocidade;
	boolean ligado;
	
	public Carro(String marca, String modelo)
	{
		this.ano = 2026;
		this.marca = marca;
		this.modelo = modelo;
	}
	
	
	public void ligar()
	{
		if (this.ligado == true)
		{
			System.out.println("ERROR !!!    O carro já esta em funcionamento. . .");
		}
		else 
		{
			this.ligado= true;
		}
	}
	
	public void desligar()
	{
		if (this.ligado == true)
		{
			this.ligado=false;
		}
		else
		{
			System.out.println("ERROR . . .     O carro ja esta ligado.");
		}
	}
	
	public void acelerar()
	{
		if (this.ligado == false)
		{
			System.out.println("ERROR. . .    Ligue o carro.");
		}
		else if (this.velocidade >= 450)
		{
			System.out.println("ERROR. . .   Velocidade máxima");
		}
		else
		{
			this.velocidade += 5;
		}
	}
	
	public void desacelerar()
	{
		if (this.ligado == false)
		{
			System.out.println("ERROR . . .    Ligue o carro");
		}
		else if (this.velocidade == 0)
		{
			System.out.println("ERROR. . . Carro ja esta parado");
		}
		else
			this.velocidade -=5;
	}
	
	public void estado()
	{
		System.out.println("Marca: " + this.marca);
		System.out.println("Modelo: " + this.modelo);
		System.out.println("Cor: " + this.cor);
		System.out.println("Ano: " + this.ano);
		System.out.println("O carro esta ligado? " + this.ligado);
		System.out.println("O carro esta a " + this.velocidade + " km/h");

		
	}
}
