package ma.projet.entites;

public class Client implements Identifiable {
	private long id;
	private String nom;
	private String prenom;
	private String email;
	private String telephone;

	private static int comp = 0;

//	THE CONSTRUCTEUR USING SOURCE ONLY 
	public Client(String nom, String prenom, String email, String telephone) {
		this.id = ++comp;
		this.nom = nom;
		this.prenom = prenom;
		this.email = email;
		this.telephone = telephone;
	}

//  toString  using source 

	@Override
	public String toString() {
		return "Client [id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", email=" + email + ", telephone="
				+ telephone + "]";
	}

}
