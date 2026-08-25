package Encapsulamento;

import java.util.Scanner;

public class Relogio implements InterRelogio {
	Scanner user = new Scanner(System.in);
	
	private int hora;
	private int minuto;
	private int seg;
	
	public Relogio (int hora, int minuto, int seg)
	{
		
	}
	
	
	@Override
	public void mudarHora() {
		if (this.minuto == 60)
		{
			this.hora = hora + 1;
		}
		else
		{
			this.minuto = minuto + 1;
		}
		
	}
	@Override
	public void mudarMin() {
		if (this.seg == 60)
		{
			this.minuto += 1;
		}
		else
		{
			this.seg += 1;
		}
		
		
	}
	@Override
	public void mostarHora() {
		
		System.out.println(this.hora);
			
	}
	@Override
	public void mostrarMin() {
		
		System.out.println(this.minuto);
	}
	@Override
	public void Alarme() {
		
		
	}
	public int getHora() {
		return hora;
	}
	public int getMinuto() {
		return minuto;
	}
	public int getSeg() {
		return seg;
	}

}
