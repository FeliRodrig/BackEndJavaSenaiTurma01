package Whilee;

import java.util.Scanner;

public class Ex2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Olá, digite -1 descobrir se o numero é impar ou par: \n");
		double q1 = ler.nextDouble();
		double result;
		while (q1 == -1) 
		{
			System.out.println("Digite o numero a ser comparado: \n");
			double numb = ler.nextDouble();
			result = numb%2;
			
			if (result == 0)
			{
				System.out.println("Este numero "+ q1 + "é par!");
			}
			else 
				System.out.println("O numero " + q1 + "é impar!");
			
		}
			System.out.println("Opção inválida! FIM DO PROGRAMA");
		

	}

}
