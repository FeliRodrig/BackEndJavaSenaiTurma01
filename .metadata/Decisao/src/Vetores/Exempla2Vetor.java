package Vetores;

public class Exempla2Vetor {

	public static void main(String[] args) {
		int n[] = new int [5];
		System.out.println("Inserindo e mostrando os valores do vetor");
		
		for(int x = 0 ; x < 5 ; x++)
		{
			n[x] = x + 3;
			System.out.println(n [x] + "\t");
		}

	}

}
