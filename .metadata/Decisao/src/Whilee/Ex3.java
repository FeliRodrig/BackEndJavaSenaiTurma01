package Whilee;

import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite -1 para visualizar a sequencia Fibonacci: \n");
		int n1 = ler.nextInt();
		
		while (n1 == -1)
		{
			int a = 1  , b = 0 , c = 0 ;
			System.out.println("\nDigite quantos numeros da sequencia de Fibonacci deseja ver: \n");
			int n2 = ler.nextInt();
			
			for (int i = 0;i <= n2; i++)
			{
				
				c=a+b;
				a=b;
				b=c;
				System.out.print(c + " ");
				
			}
			System.out.println("\nTentar novamente? (Press -1)");
			n1 = ler.nextInt();	
		}
		System.out.println("FIM DE TRANSMISSÃO! ! !");
	}

}
