package ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ExemploArrayList01 {

	public static void main(String[] args) {
		Scanner user = new Scanner(System.in);
		ArrayList<String> lista = new ArrayList<String>();
		
		System.out.println(lista);
		
		//adicionar
		
		lista .add("Logica");
		lista.add("POO ");
		lista.add("Banco de dados");
		lista.add("API REST");
		
		System.out.println(lista);
		
		System.out.println(lista.get(2));
		
		lista.add("HTML");
		
		System.out.println(lista);
		
		lista.add(0,"CSS");
		
		System.out.println(lista);
		
		lista.add(3, "Java Script");
		
		System.out.println(lista);
		
		// mudar , substituir elemento.
		
		lista.set(4, "Angular");
		
		System.out.println(lista);
		
		String x = lista.get(5);
		System.out.println(x);
		
		// lista.remove(6);
		
		System.out.println(lista);
		
		System.out.println(lista.size());
		
		// lista.remove(6);
		
		if(lista.contains("CSS"))
		{
			System.out.println("SIM, CONTÉM!");
		}
		else
		{
			System.out.println("NÃO CONTÉM.");
		}
		
		// organizar em ordem alfabetica.
		
		Collections.sort(lista);
		System.out.println(lista);
		
		//limpar tudo.
		
		lista.clear();
		System.out.println(lista);
		
	}
}
