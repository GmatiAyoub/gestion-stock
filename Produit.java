package pack1;

public abstract class Produit implements Identifiable , Stockable {
	protected String id;
	protected String nom;
	protected float prix;
	protected int quantiteStock;
	
	public Produit(String id , String nom , float prix , int quantiteStock){
		this.id=id;
		this.nom=nom;
		this.prix=prix;
		this.quantiteStock=quantiteStock;
	}
	public void approvisionner(int quantite) {
		if(quantite>0) {
			quantiteStock=quantiteStock+quantite;
		}
		else {
			System.out.println("la quantite approvisionnees doit etre positive");
		}
	}
	public int getQantiteEnStock() {
		return quantiteStock;
	}
	public boolean estDisponible() {
		return quantiteStock>0;
		/*
		if(quantiteStock>0) {
			return true;
		}
		else {
			return false;
		}*/
	}
	public String getid() {
		return id ;
	}
	public void setid(String id) {
		this.id=id;
	}
	public abstract void vendre(int quantite);
	public abstract double calculerPrixTTC();
	public abstract String getType();
	public String toString() {
		return("nom de produit"+nom
							+"id : "+ id 
							+"prix : "+prix
							+"quantite : "+quantiteStock);
	}
}
