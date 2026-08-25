package Encapsulamento;

import java.util.Scanner;

public class ExemploRelogio {

	public static void main(String[] args) {
		Scanner user = new Scanner(System.in);
		System.out.println("Defina a hora, minuto e segundo : \n");
		Relogio rolex = new Relogio(user.nextInt(), user.nextInt(), user.nextInt());
		rolex.mostarHora();
		System.out.println(rolex.getHora());
		System.out.println(rolex.getMinuto());
	}

}
