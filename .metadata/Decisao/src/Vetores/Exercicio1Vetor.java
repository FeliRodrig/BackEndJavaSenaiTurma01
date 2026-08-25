package Vetores;

import java.util.Scanner;

public class Exercicio1Vetor {

	public static void main(String[] args) {
		int vtr [] = new int [5];
		Scanner ler = new Scanner(System.in);
		System.out.print("Alimente os valores do vetor: \t");
		for(int j = 0; j <5; j++)
		{
			vtr [j] = ler.nextInt();
			
		}
		
		System.out.println("Agora digite um valor para multiplicar por cada indice do vetor: ");
		int q = ler.nextInt();
		
		for(int j = 0; j < 5 ; j++)
		{
			System.out.print(vtr[j]*q + "\t");
		}

	}

}
