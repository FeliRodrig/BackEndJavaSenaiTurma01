package Whilee;

import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
		int result;
		Scanner ler = new Scanner(System.in);
		System.out.println("OLA, SEJA BEM VINDO!!!");
		System.out.println("Digite 1 para acessar o menu de operações: ");
		int n1 = ler.nextInt();
		
		while (n1 == 1) {
		
		System.out.println("Escolha dois numeros que queira trabalhar: ");
		int num1 = ler.nextInt();
		int num2 = ler.nextInt();
		System.out.println("Agora selecione qual operação deseja realizar: ");
		System.out.println("1 - SOMA.");
		System.out.println("2 - SUBTRAÇÃO.");
		System.out.println("3 - MULTIPLICAÇÃO.");
		System.out.println("4 - DIVISÃO.");
		int eclha = ler.nextInt();
		
		if (eclha == 1) {
			result=num1+num2;
			System.out.println("Voce selecionou a SOMA, o resultado é: " + result);
			System.out.println("Deseja repitir o programa? ? ? Se sim, digite (1)");
			n1 = ler.nextInt();
			}
		else if (eclha == 2) {
			result=num1-num2;
			System.out.println("Voce selecionou a SUBTRAÇÃO, o resultado é: " + result);
			System.out.println("Deseja repitir o programa? ? ? Se sim, digite (1)");
			n1 = ler.nextInt();
			}
		else if (eclha == 3) {
			result=num1*num2;
			System.out.println("Voce selecionou a MULTIPLICAÇÃO, o resultado é: " + result);
			System.out.println("Deseja repitir o programa? ? ? Se sim, digite (1)");
			n1 = ler.nextInt();
			}
		else if (eclha == 4) {
			result=num1/num2;
			System.out.println("Voce selecionou a DIVISÃO, o resultado é: " + result);
			System.out.println("Deseja repitir o programa? ? ? Se sim, digite (1)");
			n1 = ler.nextInt();
			}
		else {
			System.out.println("Opção inválida!!");
		}
			
		}
		System.out.println("OPÇÃO INVÁLIDA!! \nFIM DO PROGRAMA!!");
				
	}
}

