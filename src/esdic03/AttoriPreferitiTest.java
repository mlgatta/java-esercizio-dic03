package esdic03;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori = new AttoriPreferiti(); // dichiaro e creo un'istanza di tipo AttoriPreferiti
		
		// popolo (o inizializzo) l'ArrayList
		mieiAttori.listaAttori.add("Jason Statham");
		mieiAttori.listaAttori.add("Tom Cruise");
		mieiAttori.listaAttori.add("Brad Pitt");
		mieiAttori.listaAttori.add("Johnny Depp");
		mieiAttori.listaAttori.add("Leonardo DiCaprio");
		mieiAttori.listaAttori.add("Tom Cruise");
		mieiAttori.listaAttori.add("Adam Sandler");
		mieiAttori.listaAttori.add("Ben Stiller");
		mieiAttori.listaAttori.add("Terry O'Quinn");
		mieiAttori.listaAttori.add("Jennifer Aniston");
		mieiAttori.listaAttori.add("Michelle Rodriguez");
		
		
		// stampo l'ArrayList sotto forma di elenco
		mieiAttori.stampaLista();
		
		// manipolazioni sull'ArrayList
		mieiAttori.listaAttori.remove(6); // rimozione per indice (del 9° elemento) e lo assegno alla variabile tipo String attoreSpostato
		
		mieiAttori.listaAttori.add(0, "Adam Sandler");
		
		// stampo l'ArrayList sotto forma di elenco dopo lo spostamento
		System.out.println();
		System.out.println();
		mieiAttori.stampaLista();
		
	}

}
