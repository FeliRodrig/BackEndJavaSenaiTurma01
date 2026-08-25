package Whilee;

import java.util.Scanner;

public class Ex4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite -1 para visualizar a tabuada: ");
		int resp = ler.nextInt();
		
		while (resp == -1)
		{
		System.out.println("Um numero para iniciar a tabuada: ");
		int inic = ler.nextInt();
			
			for(; inic <= 9; inic++) 
			{
				System.out.println("Tabuada do "+inic);
			
				for (int j = 1; j <= 10; j++)
				{
				System.out.println(inic+" X "+j+" = "+ inic*j);
				}

			}
			System.out.println("Digite -1 para repetir: ");
			resp = ler.nextInt();

		}
	}

}
