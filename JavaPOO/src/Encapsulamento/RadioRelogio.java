package Encapsulamento;

public class RadioRelogio implements InterRadio, InterRelogioProfessor {
	
	private int volume;
	private int estacao;
	private boolean ligado;
	private int hora;
	private int minuto;
	private boolean alarme;
	
	
	@Override
	public void mudarHoraProfessor(int hora) {
		
		if (this.ligado == true && hora >= 0 && hora <=23)
		{
			this.hora = hora;
		}
		else
		{
			System.out.println("ERROR!!!");
		}
	}
	
	@Override
	public void mudarminutoProfessor(int minuto) {
		if(this.ligado == true && minuto >= 0 && minuto <= 60)
		{
			this.minuto = minuto;
		}
		else
		{
			System.out.println("ERROR!!!");
		}	
	}
	
	@Override
	public void mostrarHoraProfessor() {
		
		if (this.ligado == true)
		{
			System.out.println(this.hora);
		}
		else
		{
			System.out.println("ERROR!!!");
		}
	}
	
	@Override
	public void mostrarMinutoProfessor() {
		
		if (this.ligado == true)
		{
			System.out.println(this.minuto);
		}
		else
		{
			System.out.println("ERROR!!!");
		}	
	}
	
	@Override
	public void AlarmeProfessor() {
		
		if (this.ligado == true && this.alarme)
		{
			this.alarme = false;
		}
		else if (this.ligado == true &&this.alarme== false)
		{
			this.alarme = true;
		}
		else
		{
			System.out.println("ERROR!!! Aparelho desligado");
		}		
	}
	
	@Override
	public void ligar() {
		
		if (this.ligado == true)
		{
			System.out.println("ERROR!!! Aparelho ligado");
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
			System.out.println("ERROR!!! Aparelho desligado");
		}
		else
		{
			this.ligado = false;
		}
	}
	
	@Override
	public void aumentarVol() {
		
		if (this.ligado == true && this.volume < 100)
		{
			this.volume++;
		}
		else
			System.out.println("ERROR!!!");	
	}
	
	@Override
	public void diminuirVol() {
		
		if (this.ligado == true && this.volume > 0)
		{
			this.volume--;
		}
		else
		{
			System.out.println("ERROR!!!");
		}	
	}
	
	@Override
	public void trocarEstacao() {
	
		if (this.ligado == true)
		{
			this.estacao += 5;
		}
		else
		{
			System.out.println("ERROR!!! Ligue o aparelho");
		}		
	}
}
