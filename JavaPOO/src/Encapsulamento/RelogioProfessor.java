package Encapsulamento;

public class RelogioProfessor implements InterRelogioProfessor {
	
	private int hora;
	private int minuto;
	private boolean alarme;
	
	
	@Override
	public void mudarHoraProfessor(int hora) {
		if(hora >= 0 && hora <= 23)
			this.hora = hora;
		else
			System.out.println("Hora invalida.");		
	}
	
	
	@Override
	public void mudarminutoProfessor(int minuto) {
		if(minuto >= 0 && minuto <= 60)
			this.minuto = minuto;
		else
			System.out.println("Minutagem invalida.");
		
	}
	@Override
	public void mostrarHoraProfessor() {
		System.out.println(this.hora);
		
	}
	@Override
	public void mostrarMinutoProfessor() {
		System.out.println(this.minuto);
		
	}
	@Override
	public void AlarmeProfessor() {
		if (this.alarme == true)
			this.alarme = false;
		else
			this.alarme = true;
		
	}


	public boolean isAlarme() {
		return alarme;
	}

}
