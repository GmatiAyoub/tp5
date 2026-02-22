package pack5;

public final class Etudiant extends Personne{
	public final String numeroEtudiant ;
	public String filliere;
	public double moyenne;
	
	public Etudiant(String nom,String prenom,int id,String email,String numeroEtudiant,String filliere,double moyenne) {
		super(nom,prenom,id,email);
		this.numeroEtudiant=numeroEtudiant;
		this.filliere=filliere;
		this.moyenne=moyenne;
	}
	public Etudiant(String nom,String prenom,int id,String email,String numeroEtudiant,double moyenne) {
		super(nom,prenom,id,email);
		this.numeroEtudiant=numeroEtudiant;
		this.moyenne=moyenne;
	}
	public boolean modifierMoyenne() {
		return (0<=moyenne && moyenne<=20);
	}
	public void getMention() {
		if(0<=moyenne && moyenne<=10) {
			System.out.println("refusee");
		}else if(moyenne<=12) {
			System.out.println("passable");
		}else if(moyenne<=15) {
			System.out.println("bien");
		}else
			System.out.println("excellent");
	}
	
	public void getRole() {
		System.out.println("Etudiant");
	}
	
	
	
}
