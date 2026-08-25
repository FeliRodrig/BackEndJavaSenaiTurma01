package Matrizes; // Correto.

import java.util.Scanner;

public class ExercicieMatriz01 {

	public static void main(String[] args) {
		Scanner user = new Scanner(System.in);
		int [][] mat = new int [3][4];
		int linha, coluna, numberUser;
		
		System.out.println("Digite um multiplicador: \n");
		numberUser = user.nextInt();
		
		for (linha = 0; linha <3; linha++)
		{
			for (coluna = 0; coluna <4; coluna++)
			{
				
				System.out.println("Alimente com numeros inteiros a matriz linha: " + linha + " e matriz coluna: " + coluna + "\n");
				mat[linha][coluna] = user.nextInt();
				
			}
		}
		
		System.out.println("INDICES DAS MATRIZES: ");
		
		for (linha = 0; linha <3; linha++)
		{
			System.out.println("");	
			for(coluna = 0; coluna <4; coluna++)
			{
							
				System.out.print(mat[linha][coluna] + "\t");
				
			}
		}
			for (linha = 0; linha <3 ; linha++)
			{
				for(coluna = 0; coluna <4; coluna++)
				{
					System.out.println("\nO resultado das multiplicação de " + mat[linha][coluna] +" por "+ numberUser + " será : " + (numberUser *= mat[linha][coluna]));
				}
			}
		}
	}

