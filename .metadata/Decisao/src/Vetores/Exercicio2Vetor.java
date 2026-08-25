package Vetores;

import java.util.Scanner;

public class Exercicio2Vetor {

	public static void main(String[] args) {
		int v1[] = new int [10];
		int v2[] = new int [10];
		int v3[] = new int [10];

		Scanner ler = new Scanner(System.in);
		
		System.out.println("Alimentando os dois primerios vetores: \n");
		System.out.println("índice de 10 valores do Vetor 1 :");
		for(int i = 0; i < 10; i++) 
		{			
			v1 [i] = ler.nextInt();
		}	
		System.out.println("Valores do Vetor 1: ");
		for (int i = 0; i < 10; i++)
		{
			System.out.print(v1[i] + " ,\t");
			}
		
		
		System.out.println("\n índice de 10 valores do Vetor 2 :");
		for(int i = 0; i < 10; i++) 
		{			
			v2 [i] = ler.nextInt();
		}
		System.out.println("Valores do Vetor 2: ");
		for (int i = 0; i < 10; i++)
		{
			System.out.print(v2[i] + " ,\t");
			}
		
		
		System.out.println("\n O vetor 3 correspondem a soma dos indices do Vetor 1 com o Vetor 2: \n");
		for(int i = 0; i < 10; i++)
		{	
			v3 [i] = v1[i] + v2[i];			
			System.out.print( v3[i] + " ,");			
		}
		
	}

}
