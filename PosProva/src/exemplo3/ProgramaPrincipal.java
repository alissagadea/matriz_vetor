package exemplo3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class ProgramaPrincipal {

	public static void main(String[] args) {
	
		ArrayList<Character> listaA= new ArrayList<Character>();
		LinkedList<Character>listaE = new LinkedList<Character>();
		listaA.add('A');
		listaA.add('B');
		listaA.add('C');
		listaA.add('D');
	for (int i = 0; i < listaA.size(); i++) {
		
			System.out.println(listaA.get(i));
		}
		listaE.add('E');
		listaE.add('F');
		listaE.add('G');
		listaE.add('H');
		for (int i = 0; i < listaE.size(); i++) {
			System.out.println(listaE.get(i));
			
		}
	}

}
