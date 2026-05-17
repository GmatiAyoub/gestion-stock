package pack1;

public class ProduitAlimentaire extends Produit{
	public int dateExpiration;
	public String necessiteFrais;
	
	public ProduitAlimentaire(int dateExpiration,String necessiteFrais,String id , String nom , float prix , int quantiteStock) {
		super(id,nom,prix,quantiteStock);
		this.dateExpiration=dateExpiration;
		this.necessiteFrais=necessiteFrais;
	}

	public double calculerPrixTTC() {
		return prix*1.055;
	}
	
	public int getQuantiteEnStock() {
		return quantiteStock;
	}

	public void vendre(int quantite) {
		if (quantite>0) {
			System.out.println("suffisant");
		}
		else {
			System.out.println("insuffisant");
		}
		
	}

	public String getType() {
		return("Produit Alimentaire");
	}
	
	public boolean estPerime(int dateActuelle) {
		return (dateActuelle <= dateExpiration);
	}
	public String toString() {
		return ("date expiration : "+dateExpiration);
	}
	
	

	

}
