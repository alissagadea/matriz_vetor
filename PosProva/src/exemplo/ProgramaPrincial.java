package exemplo;

import java.util.Scanner;

public class ProgramaPrincial {

	public static void main(String[] args) {
		
		int[] vetInteiros= new int[5];
		Scanner leitura = new Scanner(System.in);
		vetInteiros[0]= 3;
		vetInteiros[1]=5;
		
		System.out.println("Informe o terceiro elemento do vetor");
		vetInteiros[2]= leitura.nextInt();
		
		 for (int i = 0; i < vetInteiros.length; i++) {
			
			 System.out.println(vetInteiros[i]);
			
		}
	}

}
