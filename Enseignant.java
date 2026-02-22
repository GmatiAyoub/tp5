package pack5;

public abstract class Enseignant extends Personne {
	public String specialite;
	public int HeuresT;
	
	public Enseignant(String nom,String prenom,int id,String email,String specialite,int HeuresT) {
		super(nom,prenom,id,email);
		this.specialite=specialite;
		this.HeuresT=HeuresT;
	}
	public abstract double calculerSalaire();
	
	public void getRole() {
		System.out.println("Enseignat");
	}
}
