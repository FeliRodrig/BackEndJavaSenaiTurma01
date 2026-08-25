package Matrizes;

import java.util.Scanner;

public class ExercicieMatriz03 {

	public static void main(String[] args) {
		Scanner user = new Scanner(System.in);
		int matrizona [][] = new int [3][10];
		
		int anterior = 0, atual = 1, proximo = 0;
		int inicio, razao;
		int linha, coluna;
		
		for(linha = 0; linha <1; linha++)
		{
			for (coluna = 0; coluna <10; coluna++)
			{
				matrizona[linha][coluna] = anterior;
				System.out.print(matrizona[linha][coluna] + "\t");
				proximo=anterior + atual;
				anterior=atual;
				atual=proximo;
				
			}
		}
		
		System.out.println("\nEssa MATRIZ acabou de lhe apresentar 10 numeros da sequencia do grandissíssimo Fibonacci!!!!");
		System.out.println("");
		System.out.println("Agora, sua tarefa é me informar qual o numero que deseja iniciar a PROGRESSÃO ARITIMÉTICA, e sua razão: \n");
		System.out.println("Valor inicial: \n");
		inicio = user.nextInt();
		
		System.out.println("Razao: \n");
		razao = user.nextInt();
		
		for(linha = 1; linha<2; linha++)
		{
			for(coluna = 0; coluna<10; coluna++)
			{
				matrizona[linha][coluna] = (inicio+=razao);
				System.out.print(matrizona[linha][coluna] + "\t");
			}
		}
		
		System.out.println("\n Legal  né,agora sua tarefa é me informar qual o numero que deseja iniciar a PROGRESSÃO GEOMÉTRICA, e sua razão: \n");
		System.out.println("Valor inicial: \n");
		inicio = user.nextInt();
		
		System.out.println("Razao: \n");
		razao = user.nextInt();
		
		for(linha = 2; linha<3; linha++)
		{
			for(coluna = 0; coluna<10; coluna++)
			{
				matrizona[linha][coluna] = (inicio*=razao);
				System.out.print(matrizona[linha][coluna] + "\t");
			}
		}
	}

}
