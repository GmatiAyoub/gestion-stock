package pack1;

public class ProduitElectronique extends Produit {
	public int garantieMois;
	public String Marque;
	public String necessiteAdaptateur;
	
	public ProduitElectronique(int garantieMois,String Marque,String necessiteAdaptateur,String id , String nom , float prix , int quantiteStock ) {
		super(id,nom,prix,quantiteStock);
		this.garantieMois=garantieMois;
		this.Marque=Marque;
		this.necessiteAdaptateur=necessiteAdaptateur;
	}

	@Override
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

	public double calculerPrixTTC() {
		return prix*1.2;
	}

	
	public String getType() {
		return ("ProduitElectronique");
	}
	public boolean estSousGarantie(int moisUtilisation) {
		return garantieMois>garantieMois;
	}
	public String toString() {
		return("garantie mois"+garantieMois
				+"marque"+Marque
				+"necessiteAdaptateur"+necessiteAdaptateur);
	}
	
}
