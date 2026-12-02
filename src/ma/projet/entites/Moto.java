package ma.projet.entites;

public class Moto extends Vehicule {
	private int cylindree;

//	THE CONSTRUCTEUR USING SOURCE ONLY 

	public Moto(String immatriculation, String marque, double tarifJournalier, int cylindree) {
		super(immatriculation, marque, tarifJournalier);
		this.cylindree = cylindree;
	}

//    methode 
	public double calculerCout(int nbJours) {
		double total = tarifJournalier * nbJours;
		if (nbJours >= 5) {
			total = total * 0.9;
		}
		return total;
	}

//   instead of afficher we could use toString 
	@Override
	public String toString() {
		return "Moto [cylindree=" + cylindree + "cm³]";
	}

}