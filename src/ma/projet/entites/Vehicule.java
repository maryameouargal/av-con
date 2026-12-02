package ma.projet.entites;

public abstract class Vehicule implements Identifiable {
	protected int id;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;

//	THE CONSTRUCTEUR USING SOURCE ONLY 

	public Vehicule(String immatriculation, String marque, double tarifJournalier) {
		this.immatriculation = immatriculation;
		this.marque = marque;
		this.tarifJournalier = tarifJournalier;
	}

//	the getters using source 

	public double getTarifJournalier() {
		return tarifJournalier;
	}

//  methode 
	public abstract double calculerCout(int nbJours);
//	instead of afficher we will use toString 

	@Override
	public String toString() {
		return "Vehicule [immatriculation=" + immatriculation + ", marque=" + marque + ", tarifJournalier="
				+ tarifJournalier + "]";
	}
}
