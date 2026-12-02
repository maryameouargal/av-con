package ma.projet.entites;

public class Camion extends Vehicule {

	private int chargeMaximale;

//	THE CONSTRUCTEUR USING SOURCE ONLY 

	public Camion(String immatriculation, String marque, double tarifJournalier, int chargeMaximale) {
		super(immatriculation, marque, tarifJournalier);
		this.chargeMaximale = chargeMaximale;
	}

//   methode 
	public double calculerCout(int nbJours) {
		if (nbJours <= 5) {
			return tarifJournalier * nbJours;
		} else {
			return (tarifJournalier + 50) * nbJours;
		}
	}

//    instead of afficher we could use toString 
	@Override
	public String toString() {
		return "Camion [chargeMaximale=" + chargeMaximale + "]";
	}
}
