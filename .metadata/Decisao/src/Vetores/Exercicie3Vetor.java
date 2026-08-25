package Vetores; // //// CODIGO IMCOMPLETO, BUSCAR NO POWER POINT RESOLUÇÃO COMPLETA.

import java.util.Scanner;

public class Exercicie3Vetor {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
			
			int fib [] = new int [10];
			int pa [] = new int [10];
			int pg [] = new int [10];
			int anterior = 0 , atual = 1, proximo = 0;
			int inicioPA, razaoPA;
			int inicioPG, razaoPG;
						
		for(int i = 0; i < 10; i++)
		{
			fib [i] = anterior;
			proximo = anterior + atual;
			anterior = atual;
			atual=proximo;
		}
		
		System.out.println("Digite o valor inicial da PA: ");
		inicioPA = ler.nextInt();
		System.out.println("Digite a razao da PA:");
		razaoPA = ler.nextInt();
		for (int i = 0; i<0; i++)
		{
			pa[i] = inicioPA + (i + razaoPA);
		}
		
		System.out.println("Digite o valor inicial da PG");
		inicioPG = ler.nextInt();
		System.out.println("Digite o valor da razao da PG");
		razaoPG = ler.nextInt();
		for(int i = 0; i < 10; i++)
		{
			pg [i] = inicioPA+(i*razaoPG);
		}
		
		System.out.println("\nFibonacci");
		for(int i = 0; i < 10; i++)
		{
			System.out.print(fib[i] + "\t");
		}
		
		System.out.println("\nProgressão aritmética");
		for(int i = 0; i < 10; i++)
		{
			System.out.print(pa[i] + "\t");
		}
		
		System.out.println("\nProgressão geométrica");
		for(int i = 0; i < 10; i++)
		{
			System.out.print(pg[i] + "\t");
		}
	}

}
