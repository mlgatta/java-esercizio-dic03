package esdic03;

public class Vacanze2Test {

	public static void main(String[] args) {
		Vacanze2 mieVacanze = new Vacanze2();
		mieVacanze.setVacanze();
		mieVacanze.anniDiServizio = 1;
		mieVacanze.mostraGiorniVacanze();
		mieVacanze.anniDiServizio = 5;
		mieVacanze.mostraGiorniVacanze();
		mieVacanze.anniDiServizio = 10;
		mieVacanze.mostraGiorniVacanze();

	}

}
