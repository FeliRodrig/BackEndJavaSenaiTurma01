package Encapsulamento;

public class Radio implements InterRadio {
	
	private int volume;
	private int estacao;
	private boolean ligado;
	
	@Override
	public void ligar() {
		if (this.ligado == true)
		{
			System.out.println("ERROR! Radio ja esta ligado");
		}
		else
		{
			this.ligado = true;
		}
		
	}
	@Override
	public void desligar() {
		if (this.ligado == false)
		{
			System.out.println("ERROR! Radio ja esta desligado");
		}
		else
		{
			this.ligado = false;
		}
		
	}
	@Override
	public void aumentarVol() {
		if (this.ligado ==true && this.volume < 100)
		{
			this.volume++;
		}
		else
		{
			System.out.println("ERROR! Verifique o volume e se esta ligado");
		}

	}
	@Override
	public void diminuirVol() {
		if (this.ligado ==true && this.volume < 0)
		{
			this.volume--;
		}
		else
		{
			System.out.println("ERROR! Verifique o volume e se esta ligado");
		}
		
	}
	@Override
	public void trocarEstacao() {
		if (this.ligado == true)
		{
			this.estacao++;
		}
		else
		{
			System.out.println("ERROR! Ligue o radio");
		}

	}
	public int getVolume() {
		return volume;
	}
	public int getEstacao() {
		return estacao;
	}
	public boolean isLigado() {
		return ligado;
	}
	
}
