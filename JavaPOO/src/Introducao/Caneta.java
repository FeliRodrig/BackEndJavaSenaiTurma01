package Introducao;

public class Caneta {
	
	// 4 pilares da POO -> ABSTRAÇÃO | HERANÇA | POLIFORMISMO | ENCAPSULAMENTO.
	//Caracteristicas -> Atributos
	
	String cor;
	double ponta;
	int carga;
	boolean tampada;
	
	// Comportamentos -> Métodos
	
	public void tampar()
	{
		if (this.tampada == true)
			System.out.println("Erro...");
		else
			this.tampada = true;
	}
	
	public void destampar()
	{
		if (this.tampada == true)
		{
			this.tampada = false;
		}
		else
			System.out.println("Erro... caneta destampada.");
	}
	
	public void escrever()
	{
		if (this.tampada == true)
			System.out.println("Erro, caneta tampada. . .");
		else if (this.carga == 0)
			System.out.println("Erro, caneta sem carga");
		else
		{
			System.out.println("Escrevendo. . .");
			this.carga -= 5;
		}
	}
	
	public void estado ()
	{
		System.out.println("Cor: " + this.cor);
		System.out.println("Ponta: " + this.ponta);
		System.out.println("Tampada?: " + this.tampada);
		System.out.println("Carga: " + this.carga + "%");
	}
	
	// Contrução do método construtor.(não há definição de retorno.)
	
	public Caneta (String cor, double ponta)
	{
		this.carga = 100;
		this.tampada = true;
		this.cor = cor;
		this.ponta = ponta;
	}
}
