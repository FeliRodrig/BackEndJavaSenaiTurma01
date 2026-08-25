package Heranca;

public class Escola {

	public static void main(String[] args) {
		
			Aluno a = new Aluno();
			Professor prof = new Professor();
			
			a.nome = "Enzo";
			a.setNome("Felipe");
			a.setIdade(28);
			a.setCurso("ADS");
			a.aniversario();
			prof.setNome("Anderson");
			prof.setIdade(49);
			prof.setDisciplina("POO");
			prof.setSalario(20000);
			prof.aniversario();
			prof.aumentarSalario(2000);
			
			System.out.println("Dados do(a) Aluno(a): \t");
			System.out.println("Nome: " + a.getNome());
			System.out.println("Idade: " + a.getIdade());
			System.out.println("Curso: " + a.getCurso());
			System.out.println("\nDados do Professor: \t");
			System.out.println("Nome: " + prof.getNome());
			System.out.println("Idade: " + prof.getIdade());
			System.out.println("Disciplina: " + prof.getDisciplina());
			System.out.println("Salario: " + prof.getSalario());
			

	}

}
