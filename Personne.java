package pack5;

public abstract class Personne {
	public String nom;
	public String prenom;
	public final int id;
	public String email;
	
	public Personne(String nom,String prenom,int id,String email) {
		this.nom=nom;
		this.prenom=prenom;
		this.id=id;
		this.email=email;
	}
	
	public String getNom() {
		return nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public int getId() {
		return id;
	}
	public String getEmail() {
		return email;
	}
	public void setNom(String nom) {
		this.nom=nom;
	}
	public void setPreom(String prenom) {
		this.prenom=prenom;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	
	public abstract void getRole();
	
	public String toString() {
		return (nom +" "+ prenom +"("+id+")");
	}
	
	public void equals() {
		
	}
}
