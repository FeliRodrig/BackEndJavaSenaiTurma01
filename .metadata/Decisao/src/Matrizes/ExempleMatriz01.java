package Matrizes;

import java.util.Scanner;

public class ExempleMatriz01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int [][] mat = new int [3][3];
		int soma = 0, linha, coluna;
		
		for(linha = 0; linha < 3;linha++)
		{
			for(coluna = 0; coluna < 3; coluna++)
			{
				System.out.println("Digite o valor para linha " + linha + " e coluna " + coluna);
				mat [linha][coluna] = sc.nextInt();
				soma += mat[linha][coluna];
			}
		}
		for (linha = 0; linha <3; linha++)
		{
			System.out.println("");
			for (coluna = 0; coluna <3; coluna++)
			{
				System.out.print(mat[linha][coluna] + "\t");
			}
		}
		System.out.println("\nA soma dos valores da matriz é: " + soma);
	}

}
