package esdic03;

public class Vacanze2 {
	public int anniDiServizio; // dichiaro una variabile tipo int
	public int [] giorniVacanze; // dichiarazione di un array di int di nome giorniVacanze
	
	public void setVacanze() {
		giorniVacanze = new int[7];
		giorniVacanze[0] = 10; // per i dipendenti con < 1 anno di servizio
		giorniVacanze[1] = 15; // per i dipendenti con 1-3 anni di servizio
		giorniVacanze[2] = 15; // per i dipendenti con 1-3 anni di servizio
		giorniVacanze[3] = 15; // per i dipendenti con 1-3 anni di servizio
		giorniVacanze[4] = 20; // per i dipendenti con 4-5 anni di servizio
		giorniVacanze[5] = 20; // per i dipendenti con 4-5 anni di servizio
		giorniVacanze[6] = 25; // per i dipendenti con > 5 anni di servizio
	}
	
	public void mostraGiorniVacanze() {
		
		if (anniDiServizio < 0) {
			System.out.println("Valore non valido: gli anni di servizio non possono essere negativi."); // escludo tutti i valori negativi alla variabile anniDiServizio perché non può esserlo
		} else {
			int indice = anniDiServizio; // dichiaro la variabile indice, e assegno direttamente in essa il valore degli anni di servizio, così i giorni delle vacanze prenderanno direttamente il valore dal loro indice array
			
			 if (indice > 5) {
				 indice = 6; // se gli anni di servizio saranno maggiori di 5, devo prevedere anche quelli fuori dall'indice massimo di array, e quindi assegno direttamente 6
			 }
		        
		        // stampo i giorni di ferie spettanti in base agli anni di servizio
		        System.out.println("Giorni di vacanza: " + giorniVacanze[indice]);
		        
		}
         
    }
	
	
}
