package esdic03;

public class Vacanze {
	public int anniDiServizio; // dichiaro una variabile tipo int
	public int [] giorniVacanze; // dichiarazione di un array di int di nome giorniVacanze
	
	public void setVacanze() {
		giorniVacanze = new int[4];
		giorniVacanze[0] = 10; // per i dipendenti con < 1 anno di servizio
		giorniVacanze[1] = 15; // per i dipendenti con 1-3 anni di servizio
		giorniVacanze[2] = 20; // per i dipendenti con 4-5 anni di servizio
		giorniVacanze[3] = 25; // per i dipendenti con > 5 anni di servizio
	}
	
	// stampo i giorni di ferie spettanti in base agli anni di servizio (con If/Else)
	public void mostraGiorniVacanze() {
		if (anniDiServizio < 0) {
			System.out.println("Valore non valido: gli anni di servizio non possono essere negativi."); // escludo tutti i valori negativi alla variabile anniDiServizio perché non può esserlo
		} else if (anniDiServizio < 1) {
			System.out.println("Giorni di vacanza: " + giorniVacanze[0]);
		} else if (anniDiServizio >= 1 && anniDiServizio <= 3) {
			System.out.println("Giorni di vacanza: " + giorniVacanze[1]);
		} else if (anniDiServizio >= 4 && anniDiServizio <= 5) {
			System.out.println("Giorni di vacanza: " + giorniVacanze[2]);
		} else {
			System.out.println("Giorni di vacanza: " + giorniVacanze[3]);
		}
	}
		
}
