package Matrizes;

import java.util.Scanner;

public class ExercicieMatriz02 {

	public static void main(String[] args) {
		Scanner user = new Scanner(System.in);
		int mtz1 [][] = new int [3][4];
		int mtz2 [][] = new int [3][4];
		int mtz3 [][] = new int [3][4];
		int linha, coluna;
		
		System.out.println("Alimente os indices das duas matrizes a seguir: \n");
		for(linha = 0; linha <3; linha++)
		{
			for(coluna = 0; coluna <4; coluna++)
			{
				System.out.println("Matriz1 linha " + linha + " e coluna " + coluna);
				mtz1[linha][coluna] = user.nextInt();
			}
		}
				System.out.println("Faça o mesmo para matriz 2: \n");
				
		for(linha = 0; linha <3; linha++)
		{
			for(coluna = 0; coluna <4; coluna++)
			{
				System.out.println("Matriz1 linha " + linha + " e coluna " + coluna);
				mtz2[linha][coluna] = user.nextInt();
			}
		}
				System.out.println("Estes são os indices das matrizes 1 e 2: \n");
				
				for(linha = 0; linha <3; linha++)
				{
					for(coluna = 0; coluna <4; coluna++)
					{
						System.out.print(mtz1[linha][coluna] + "  ");
					}
				}
				for(linha = 0; linha <3; linha++)
				{
					for(coluna = 0; coluna <4; coluna++)
					{
						System.out.print(mtz2[linha][coluna] + "  ");
					}
				}
				
				System.out.println("");
				System.out.println("A Matriz3 será o produto da soma das matrizes anteriores: \n");
				
			for(linha = 0; linha <3; linha++)
			{
				for(coluna = 0; coluna <4; coluna++)
				{
					System.out.print((mtz3[linha][coluna] = mtz1[linha][coluna] + mtz2[linha][coluna]) + "\t");
				}
			}
		
	}

}
