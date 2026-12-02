package ma.projet.entites;

public class Location implements Identifiable {
	private int id;
	private Client client;
	private Vehicule vehicule;
	private int nbJours;

	public Location(int id, Client client, Vehicule vehicule, int nbJours) {
		this.id = id;
		this.client = client;
		this.vehicule = vehicule;
		this.nbJours = nbJours;
	}

	public int getId() {
		return id;
	}

	public Client getClient() {
		return client;
	}

	public Vehicule getVehicule() {
		return vehicule;
	}

	public int getNbJours() {
		return nbJours;
	}

	@Override
	public String toString() {
		return "Location [id=" + id + ", client=" + client + ", vehicule=" + vehicule + ", nbJours=" + nbJours + "]";
	}

}
