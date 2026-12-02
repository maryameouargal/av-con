package ma.projet.entites;

public class Voiture extends Vehicule {

	private int nbPlaces;

//	THE CONSTRUCTEUR USING SOURCE ONLY 

	public Voiture(String immatriculation, String marque, double tarifJournalier, int nbPlaces) {
		super(immatriculation, marque, tarifJournalier);
		this.nbPlaces = nbPlaces;
	}

//   methode 
	public double calculerCout(int nbJours) {
		if (nbPlaces <= 5) {
			return tarifJournalier * nbJours;
		} else {
			return (tarifJournalier + 50) * nbJours;
		}
	}

//    instead of afficher we could use toString 

	@Override
	public String toString() {
		return "Voiture [nbPlaces=" + nbPlaces + "]";
	}

}
