package Vetores;

import java.util.Scanner;

public class Example1Vetor {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int v[] = new int[5];
		for(int x = 0; x < 5; x++) 
		{
			System.out.println("Digite um valor para o indice " + x + ":");
			v [x] = ler.nextInt();
		}
		for(int x = 0; x < 5; x++)
		{
			System.out.print(v[x] + "\t");
		}
	}

}
