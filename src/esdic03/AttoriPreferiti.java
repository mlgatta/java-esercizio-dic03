package esdic03;
import java.util.ArrayList;

public class AttoriPreferiti {
	public ArrayList<String> listaAttori = new  ArrayList<>(); // dichiaro e creo l'ArrayList di String di nome listaAttori
	
	
	public void stampaLista() {
		System.out.println("Elenco Attori Preferiti");
		System.out.println();
		
		// stampo l'ArrayList sotto forma di elenco
		for (int i = 0; i < listaAttori.size(); i++) { // size() recupera la dimensione dell'ArrayList
			System.out.println("* " + listaAttori.get(i));
		}
	}
}
