package pack1;

public class GestionnaireStock {
	    private Produit produit;
	    private String emplacement;
	    
	    public GestionnaireStock(Produit produit, String emplacement) {
	        this.produit = produit;
	        this.emplacement = emplacement;
	    }
	    
	    public void afficherEtatProduit() {
	        System.out.println("Emplacement : " + emplacement);
	        System.out.println(produit.toString());
	        System.out.println("Prix TTC : " + Produit.calculerPrixTTC());
	    }
	    
	    public void effectuerApprovisionnement(int quantite) {
	        produit.approvisionner(quantite);
	    }
	    
	    public void effectuerVente(int quantite) {
	        produit.vendre(quantite);
	    }
	    
	    public void verifierDisponibilite() {
	        if (produit.estDisponible()) {
	            System.out.println("Le produit " + produit.getType() + " " + produit.getId() + 
	                               " est disponible. Stock : " + produit.getQuantiteEnStock());
	        } else {
	            System.out.println("Le produit " + produit.getType() + " " + produit.getId() + " n'est PAS disponible (stock épuisé).");
	        }
	    }
	    
	    public void afficherPrixTTC() {
	        System.out.println("Prix TTC de " + produit.getType() + " " + produit.getNom() + 
	                           " : " + produit.calculerPrixTTC() + "€");
	    }
	    
	    public boolean comparerProduits(Produit autreProduit) {
	        return this.produit.getId().equals(autreProduit.getId());
	    }
	}

}
