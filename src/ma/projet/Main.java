package ma.projet;

import ma.projet.entites.Vehicule;
import ma.projet.entites.Voiture;
import ma.projet.entites.Moto;
import ma.projet.entites.Camion;

public class Main {
	public static void main(String[] args) {
		// Véhicules
		Voiture v1 = new Voiture("1-A-1", "Dacia", 300, 5);
		Moto m1 = new Moto("2-B-2", "Tesla", 400, 7);
		Camion c1 = new Camion("3-C-3", "BMW", 150, 125);

		// Tableau de véhicules
		Vehicule[] vehicules = { v1, m1, c1 };
	}
}
